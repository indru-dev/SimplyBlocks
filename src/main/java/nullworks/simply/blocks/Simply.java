package nullworks.simply.blocks;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import nullworks.simply.blocks.providers.SimplyItemsProvider;

public class Simply {

    public static void Generate(FabricDataGenerator fabricDataGenerator) {

        FabricDataGenerator.Pack SimplyPack = fabricDataGenerator.createPack();
        SimplyPack.addProvider(SimplyItemsProvider::new);

    }

}
