package nullworks.simply.blocks.providers;

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import nullworks.simply.blocks.internal.SimplyInstance;
import nullworks.simply.blocks.items.SimplyItemInst;
import nullworks.simply.blocks.items.SimplyItemTranslation;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class SimplyEnglishProviders extends FabricLanguageProvider {
    public SimplyEnglishProviders(
            FabricPackOutput output,
            CompletableFuture<HolderLookup.Provider> lookup
    ) {
        super(output, "en_us", lookup);
    }

    @Override
    public @NotNull String getName() { return "SimplyEnglishProviders"; }

    @Override
    public void generateTranslations(
            HolderLookup.Provider lookup,
            TranslationBuilder builder
    ) {
        SimplyItemInst.generateTranslations(builder);
    }

}
