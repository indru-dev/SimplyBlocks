package nullworks.simply.blocks.providers;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import nullworks.simply.blocks.items.SimplyItem;
import nullworks.simply.blocks.items.SimplyItemInst;
import org.jetbrains.annotations.NotNull;

public class SimplyModelProviders extends FabricModelProvider {

    public SimplyModelProviders(FabricPackOutput output) { super(output); }
    @Override public @NotNull String getName() { return "SimplyItemsProvider"; }

    // For blocks
    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {}

    // For items
    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        for (SimplyItem inst : SimplyItemInst.GetRegistry()) {

            Identifier model = ModelTemplates.FLAT_ITEM.create(
                    inst.item(),
                    TextureMapping.singleSlot(TextureSlot.LAYER0, new Material(inst.texture())),
                    itemModelGenerators.modelOutput
            );

            itemModelGenerators.itemModelOutput.accept(
                    inst.item(),
                    ItemModelUtils.plainModel(model)
            );

        }
    }

}
