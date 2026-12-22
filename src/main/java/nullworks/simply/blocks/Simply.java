package nullworks.simply.blocks;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import nullworks.simply.blocks.providers.NWSBEnglishProviders;
import nullworks.simply.blocks.providers.NWSBModelProviders;

public class Simply {

    public static void Generate(FabricDataGenerator generator) {

        FabricDataGenerator.Pack pack = generator.createPack();

        // Models
        pack.addProvider(NWSBModelProviders::new);

        // Translations
        pack.addProvider(NWSBEnglishProviders::new);

    }

}
