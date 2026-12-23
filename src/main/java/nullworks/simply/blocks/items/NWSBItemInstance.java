package nullworks.simply.blocks.items;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.resources.model.sprite.Material;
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
import nullworks.simply.blocks.items.data.NWSBItemModelData;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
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

         register(this, item);
         created = true;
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

    // We need model handling.
    // Instead of every kind of model subclassing this,
    // We use a different approach.

    ModelTemplate template = ModelTemplates.FLAT_ITEM;
    boolean template_changed = false;

    // For single texture items.
    Identifier texture;
    boolean textureAssigned = false;

    // For composite texture items.
    List<Identifier> texlist = new ArrayList<>();
    // Uses the above textureAssigned guard.
    boolean isCompositeTex = false;

    public T texture(@NotBlank String texture) {
        isBlank(MODID, "Mod ID");
        isBlank(texture, "Texture");
        if (textureAssigned) throw new IllegalStateException("Texture passed in for item '" + NAME + "' from mod '" + MODID + "' twice.");
        this.texture = Identifier.fromNamespaceAndPath(MODID, "item/" + texture);
        this.textureAssigned = true;
        return self();
    }

    public T layered(String... layers) {
        isBlank(MODID, "Mod ID");
        if (layers.length < 2 || layers.length > 3)
            throw new IllegalStateException("Layers of texture given to item '" + NAME + "' from mod '" + MODID + "' is less than 2 or greater than 3.");
        if (Arrays.stream(layers).toList().isEmpty())
            throw new IllegalArgumentException("Layers of texture given to item '" + NAME + "' from mod '" + MODID + "' is empty.");
        if (textureAssigned) throw new IllegalStateException("Texture passed in for item '" + NAME + "' from mod '" + MODID + "' twice.");

        // Model Identification
        if (template_changed) throw new IllegalStateException("Template already assigned in item '" + NAME + "' from mod '" + MODID + "'.");
        if (layers.length == 2) this.template = ModelTemplates.TWO_LAYERED_ITEM;
        if (layers.length == 3) this.template = ModelTemplates.THREE_LAYERED_ITEM;
        template_changed = true;

        for (String layer : layers) {
            texlist.add(Identifier.fromNamespaceAndPath(MODID, "item/" + layer));
        }
        this.textureAssigned = true;
        this.isCompositeTex = true;
        return self();
    }

    private static List<NWSBItemModelData> registry = new ArrayList<>();
    public static List<NWSBItemModelData> GetRegistry() { return registry; }

    // This code is WAY too messy..... I definitely need to rework this.
    // Please do not refer to this method.
    private static void register(NWSBItemInstance<?> self, Item item) {
        if (self.isCompositeTex) {
            var top = self.texlist.size();
            TextureMapping map = new TextureMapping();

            if (top == 2 && self.template != ModelTemplates.TWO_LAYERED_ITEM)
                throw new IllegalStateException("Invalid model template '" + self.template.toString() + "' for item with two textures.");
            if (top == 3 && self.template != ModelTemplates.THREE_LAYERED_ITEM)
                throw new IllegalStateException("Invalid model template '" + self.template.toString() + "' for item with three textures.");

            int tex_index = 0;
            for (Identifier tex : self.texlist) {
                TextureSlot slot = switch (tex_index) {
                    case 0 -> TextureSlot.LAYER0;
                    case 1 -> TextureSlot.LAYER1;
                    case 2 -> TextureSlot.LAYER2;
                    default -> throw new IllegalStateException("Texture Slot not calculatable on registry of SimplyItemInstance.");
                };

                map.put(slot, new Material(tex));
                tex_index++;
            }

            registry.add(new NWSBItemModelData(
                    item,
                    top,
                    self.template,
                    map
            ));
        } else {
            if (!self.textureAssigned)
                registry.add(new NWSBItemModelData(
                        item,
                        0,
                        self.template,
                        null
                ));

            registry.add(new NWSBItemModelData(
                    item,
                    1,
                    self.template,
                    TextureMapping.singleSlot(TextureSlot.LAYER0, new Material(self.texture))
            ));
        }
    }

    // Now that that is done, we can add a generating function for Datagen.
    public static void generateModels(ItemModelGenerators generators) {
        for (NWSBItemModelData data : registry) {

            if (data.top() == 0) generators.generateFlatItem(data.item(), data.model());
            else {
                Identifier model = data.model().create(
                        data.item(),
                        data.layers(),
                        generators.modelOutput
                );
                generators.itemModelOutput.accept(data.item(), ItemModelUtils.plainModel(model));
            }

        }
    }

    // Now, we add functions for users to configure the model.
    public T isHandheld() {
        isBlank(ID, "ID");
        if (template_changed) throw new IllegalStateException("Model already written to item '" + ID);
        template = ModelTemplates.FLAT_HANDHELD_ITEM;
        template_changed = true;
        return self();
    }

    public T isMace() {
        isBlank(ID, "ID");
        if (template_changed) throw new IllegalStateException("Model already written to item '" + ID);
        template = ModelTemplates.FLAT_HANDHELD_MACE_ITEM;
        template_changed = true;
        return self();
    }

    public T isRod() {
        isBlank(ID, "ID");
        if (template_changed) throw new IllegalStateException("Model already written to item '" + ID);
        template = ModelTemplates.FLAT_HANDHELD_ROD_ITEM;
        template_changed = true;
        return self();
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
