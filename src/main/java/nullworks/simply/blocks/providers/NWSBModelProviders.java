package nullworks.simply.blocks.providers;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import nullworks.simply.blocks.items.NWSBItemInstance;
import org.jetbrains.annotations.NotNull;

public class NWSBModelProviders extends FabricModelProvider {

    public NWSBModelProviders(FabricPackOutput output) { super(output); }
    @Override public @NotNull String getName() { return "SimplyModelProviders"; }

    // For blocks
    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {}

    // For items
    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        // We have to consider each item type.

        // Flat Items.
        NWSBItemInstance.generateModels(itemModelGenerators);

    }

}
