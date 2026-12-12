package nullworks.simply.blocks.items;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import nullworks.simply.blocks.contracts.SimplyRegistry;
import nullworks.simply.blocks.internal.SimplyInstance;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;


@SimplyRegistry(method = "create")
public class SimplyItemInst extends SimplyInstance<SimplyItemInst> {

    // The following code satisfies the abstract parent class.
    @Override public String getModuleName() { return "SimplyItems"; }
    @Override public String getGeneratorName() { return "Item"; }
    public SimplyItemInst(String MOD_ID) {
        super(MOD_ID);
    }

    // We add our own texture function.
    private Identifier layer0;
    public Identifier GetTex0() { return layer0; }

    public SimplyItemInst flat_item(@NotBlank String texture) {
        isBlank(texture, "texture");
        this.layer0 = Identifier.fromNamespaceAndPath(MODID, texture);
        return self();
    }

    // SimplyRegistry scans the source for a method named "create" as we gave it.
    public Item create() {
         Item item = Helper.register(
                 Helper.createID(MODID, ID),
                 Item::new,
                 new Item.Properties()
         );

         registry.add(new SimplyItem(item, layer0));
         return item;
    }

    // This registry is for Data Generation.
    // It generates Item Models.
    private static List<SimplyItem> registry = new ArrayList<>();
    public static List<SimplyItem> GetRegistry() { return registry; }

}

// Just a helper class.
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
