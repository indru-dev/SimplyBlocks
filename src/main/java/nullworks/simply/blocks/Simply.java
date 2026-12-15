package nullworks.simply.blocks;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import nullworks.simply.blocks.providers.SimplyEnglishProviders;
import nullworks.simply.blocks.providers.SimplyModelProviders;

public class Simply {

    public static void Generate(FabricDataGenerator generator) {

        FabricDataGenerator.Pack pack = generator.createPack();

        // Models
        pack.addProvider(SimplyModelProviders::new);

        // Translations
        pack.addProvider(SimplyEnglishProviders::new);

    }

}
