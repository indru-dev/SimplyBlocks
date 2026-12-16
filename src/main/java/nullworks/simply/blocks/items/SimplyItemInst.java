package nullworks.simply.blocks.items;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import nullworks.simply.blocks.internal.SimplyInstance;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;


public abstract class SimplyItemInst <T extends SimplyItemInst<T>> extends SimplyInstance<T> {

    // The following code satisfies the abstract parent class.
    @Override public String getModuleName() { return "SimplyItems"; }
    public SimplyItemInst(String MOD_ID) {
        super(MOD_ID);
    }

    // SimplyRegistry scans the source for a method named "create" as we gave it.
    // Unused Return Value is a warning that none of us cares about anyway.
    // Again, never suppress warnings unless you know what you're doing.
    @SuppressWarnings("UnusedReturnValue")
    public Item create() {
         isBlank(ID, "id");
         isBlank(MODID, "Mod ID");

         Item item = Helper.register(
                 Helper.createID(MODID, ID),
                 Item::new,
                 new Item.Properties()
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
            translations.add(new SimplyItemTranslation(item, NAME));
         }

         register(item);
         return item;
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
    protected static List<SimplyItemTranslation> translations = new ArrayList<>();
    public static List<SimplyItemTranslation> GetTranslations() { return translations; }

    public static void generateTranslations(FabricLanguageProvider.TranslationBuilder builder) {
        if (translations.isEmpty()) return;
        for (SimplyItemTranslation translation : translations) {
            builder.add(translation.item(), translation.Name());
        }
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
