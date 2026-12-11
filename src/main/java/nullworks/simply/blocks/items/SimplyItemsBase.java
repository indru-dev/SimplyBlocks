package nullworks.simply.blocks.items;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class SimplyItemsBase {

    // Constructor & Initialization
    public SimplyItemsBase(String MOD_ID) {
        this.MODID = MOD_ID;
    }

    public static void init() {}

    // Essential Variables
    private String MODID;
    private String ID;
    private String NAME;

    // Getters
    public String GetID() { return ID; }
    public String GetModID() { return MODID; }
    public String GetName() { return NAME; }

    // Helper Methods
    private static ResourceKey<Item> createItemID(String id, String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(id, name));
    }

    private static Item register(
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

    // Fluent API
    public SimplyItemsBase name(@NotBlank String name) {
        this.NAME = name;
        return this;
    }

    public SimplyItemsBase id(@NotBlank String id) {
        this.ID = id;
        return this;
    }

    // Registries
    private static List<Item> registry = new ArrayList<>();
    public static List<Item> GetRegistry() { return registry; }

    public Item create() {

        Item item = register(
                createItemID(MODID, ID),
                Item::new,
                new Item.Properties()
        );

        registry.add(item);
        return item;
    }

}
