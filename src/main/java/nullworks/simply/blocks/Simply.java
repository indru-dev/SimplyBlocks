package nullworks.simply.blocks;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import nullworks.simply.blocks.items.SimplyItemsProvider;

public class Simply {

    public static void Generate(FabricDataGenerator generator) {

        FabricDataGenerator.Pack pack = generator.createPack();

        // Item Models
        pack.addProvider(SimplyItemsProvider::new);

    }

}
