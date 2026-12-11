package nullworks.simply.blocks.items;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.item.Item;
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
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        for (Item item : SimplyItemsBase.GetRegistry()) {
            itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
    }

}
