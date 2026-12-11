package nullworks.simply.blocks.providers;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.item.Item;
import nullworks.simply.blocks.templates.SimplyItemBase;
import org.jetbrains.annotations.NotNull;

public class SimplyItemsProvider extends FabricModelProvider {
    public SimplyItemsProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public @NotNull String getName() {
        return "SimplyItemsProvider";
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        for (Item item : SimplyItemBase.GetRegistries()) {
            itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
    }

}
