package nullworks.simply.blocks.items;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.*;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import nullworks.simply.blocks.api.food.NWSBFoodDataInstance;
import nullworks.simply.blocks.internal.NWSBInstance;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;


public abstract class NWSBItemInstance<T extends NWSBItemInstance<T>> extends NWSBInstance<T> {

    // The following code satisfies the abstract parent class.
    @Override public String getModuleName() { return "SimplyItems"; }

    // A list of item components.
    // This is for things like foods, compostables, etc.
    List<ComponentEntry<?>> props = new ArrayList<>();

    public NWSBItemInstance(String MOD_ID) {
        super(MOD_ID);
    }

    public boolean created = false;
    // Unused Return Value is a warning that none of us cares about anyway.
    // Again, never suppress warnings unless you know what you're doing.
    @SuppressWarnings("UnusedReturnValue")
    public SimplyItem create() {
        isBlank(ID, "id");
        isBlank(MODID, "Mod ID");

        if (created)
            throw new IllegalStateException(
                    "While creating an Item '" + ID + "' SimplyItems received two .create() calls."
            );

        // We apply item properties.
        // Using data components in 26.3
        Item.Properties settings = new Item.Properties();

        for (ComponentEntry<?> entry : props) {
            entry.applyTo(settings);
        }

         Item item = Helper.register(
                 Helper.createID(MODID, ID),
                 Item::new,
                 settings
         );

         // Creative Tabs
         if (!tabs.isEmpty()) {
             for (ResourceKey<CreativeModeTab> tab : tabs) {
                 CreativeModeTabEvents.modifyOutputEvent(tab)
                         .register((creative) -> creative.accept(item));
             }
         }

         // We add the name of our item to translations.
         if (strNotNull(NAME)) {
            translations.add(new NWSBItemTranslation(item, NAME));
         }

         register(item);
         return new SimplyItem(item);
    }

    // In case they do not want the extended SimplyItem API.
    public Item createItem() {
        return create().get();
    }

    // We allow functionality for creative tabs.
    private List<ResourceKey<CreativeModeTab>> tabs = new ArrayList<>();
    public List<ResourceKey<CreativeModeTab>> GetCreativeTabs() { return tabs; }

    public T creativeTab(@NotNull ResourceKey<CreativeModeTab> tab) {
        Objects.requireNonNull(tab, "Creative Tab argument provided to :" + getModuleName() + " is invalid.");
        tabs.add(tab);
        return self();
    }

    // This gets filled in depending on item type.
    // Important for textures and models.
    // They must also check the validity of any functions they use (like texture())
    public abstract void register(Item item);

    // We add a translation registry.
    // This gives our items actual english names.
    protected static List<NWSBItemTranslation> translations = new ArrayList<>();
    public static List<NWSBItemTranslation> GetTranslations() { return translations; }

    public static void generateTranslations(FabricLanguageProvider.TranslationBuilder builder) {
        if (translations.isEmpty()) return;
        for (NWSBItemTranslation translation : translations) {
            builder.add(translation.item(), translation.Name());
        }
    }

    /*
    Fuel Component
     */
    // We handle every case of .fuel(ResolvableArguments)
    public T fuel(ResolvableInt burntime, ResolvableFloat multiplier) {
        this.props.add(new ComponentEntry<>(DataComponents.COOKING_FUEL, new CookingFuel(burntime, multiplier)));
        return self();
    }
    // Substitute for primitive data types.
    public T fuel(int burntime, float multiplier) {
        return fuel(
                new ResolvableInt.Constant(burntime),
                new ResolvableFloat.Constant(multiplier)
        );
    }
    // Default multiplier.
    public T fuel(int burntime) {
        return fuel(
                new ResolvableInt.Constant(burntime),
                ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)
        );
    }


    // We also have multiple cases of .fuel(Context<>Provider)
    public T fuel(
            ResourceKey<ContextIntProvider> burntime,
            ResourceKey<ContextFloatProvider> multiplier
    ) {
        this.props.add(new ComponentEntry<>(
                DataComponents.COOKING_FUEL,
                new CookingFuel(
                        ResolvableInt.fromKey(burntime),
                        ResolvableFloat.fromKey(multiplier)
                )
        ));
        return self();
    }
    // Default multiplier.
    public T fuel(ResourceKey<ContextIntProvider> burntime) {
        return fuel(burntime, ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER);
    }
    // Pure default, resorting to Coal.
    public T fuel() {
        return fuel(ContextIntProviders.COOKING_TIME_COAL);
    }


    /*
    Food
     */
    // Food Properties is handled through a different API.
    // Like creative tabs.
    public T food(FoodProperties properties) {
        this.props.add(new ComponentEntry<>(DataComponents.FOOD, properties));
        return self();
    }

    public T food(NWSBFoodDataInstance properties) {
        this.props.add(new ComponentEntry<>(DataComponents.FOOD, properties.buildProperties()));
        return self();
    }

    // Custom effects on consuming.
    public T consumable(Consumable consumable) {
        this.props.add(new ComponentEntry<>(DataComponents.CONSUMABLE, consumable));
        return self();
    }

    /*
    Compostable
     */
    // Composting uses a ResourceKey<ContextIntProvider>
    public T compostable(ResourceKey<ContextIntProvider> layers) {
        this.props.add(new ComponentEntry<>(DataComponents.COMPOSTABLE, new Compostable(layers)));
        return self();
    }

    // But we also allow custom layer count.
    public T compostable(int layers) {
        this.props.add(new ComponentEntry<>(
                DataComponents.COMPOSTABLE,
                new Compostable(new ResolvableInt.Constant(layers))
        ));
        return self();
    }

    /*
    Spawn Eggs
     */
    public T spawnegg(EntityType<?> entity, CompoundTag tags) {
        this.props.add(new ComponentEntry<>(
                DataComponents.ENTITY_DATA,
                TypedEntityData.of(entity, tags)
        ));
        return self();
    }
    // For no tags.
    public T spawnegg(EntityType<?> entity) {
        return spawnegg(entity, new CompoundTag());
    }

}

// Just a helper class.
// It follows the official Fabric Docs 26.3 for creating Items.
class Helper {

    public static ResourceKey<Item> createID(String id, String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(id, name));
    }

    public static Item register(
            ResourceKey<Item> key,
            Function<Item.Properties, Item> factory,
            Item.Properties properties
    ) {
        // Create item
        Item item = factory.apply(properties.setId(key));

        // Register item
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

}

// This record holds information,
// About >=26.3 data components.
//? if >=26.3 {
record ComponentEntry <T> (DataComponentType<T> type, T value) {
    void applyTo(Item.Properties props) {
        props.component(type, value);
    }
}
//?}
