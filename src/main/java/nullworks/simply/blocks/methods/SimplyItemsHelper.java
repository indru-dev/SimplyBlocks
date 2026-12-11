package nullworks.simply.blocks.methods;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class SimplyItemsHelper {

    public static ResourceKey<Item> genItemID(String id, String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(id, name));
    }

    public static Item registerItem(
            ResourceKey<Item> key,
            Function<Item.Properties, Item> itemFunction,
            Item.Properties properties
    ) {
        Item item = itemFunction.apply(properties.setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

}
