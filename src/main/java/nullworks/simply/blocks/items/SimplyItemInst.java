package nullworks.simply.blocks.items;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import nullworks.simply.blocks.internal.SimplyInstance;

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
        isBlank(NAME, "name");
        isBlank(ID, "id");
        isBlank(MODID, "Mod ID");

         Item item = Helper.register(
                 Helper.createID(MODID, ID),
                 Item::new,
                 new Item.Properties()
         );

         register(item);
         return item;
    }

    // This gets filled in depending on item type.
    // Important for textures and models.
    // They must also check the validity of any functions they use (like texture())
    public abstract void register(Item item);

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
