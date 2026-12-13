package nullworks.simply.blocks.items.types;

import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import nullworks.simply.blocks.items.SimplyItemInst;
import nullworks.simply.blocks.items.data.SimplyFlatItemData;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

public class SimplyFlatItem extends SimplyItemInst<SimplyFlatItem> {

    public SimplyFlatItem(String MOD_ID) { super(MOD_ID); }
    @Override
    public String getGeneratorName() { return "Flat Item"; }

    // A flat item has one texture.
    Identifier layer0 = Identifier.fromNamespaceAndPath(MODID, "");
    boolean tex0;
    public Identifier GetTexture() { return layer0; }

    public SimplyFlatItem texture(@NotBlank String texture) {
        isBlank(texture, "texture");
        tex0 = true;
        this.layer0 = Identifier.fromNamespaceAndPath(MODID, texture);
        return self();
    }

    /*
    To create a register.
    Because each item has a different amount of textures,
    and has different functions in Data Generation.
     */
    private static List<SimplyFlatItemData> registry = new ArrayList<>();
    public static List<SimplyFlatItemData> GetRegistry() { return registry; }

    @Override
    public void register(Item item) {
        registry.add(new SimplyFlatItemData(item, tex0, layer0));
    }

    public static void generate(ItemModelGenerators itemModelGenerators) {
        for (SimplyFlatItemData dat : registry) {
            if (!(dat.tex0())) {
                itemModelGenerators.generateFlatItem(dat.item(), ModelTemplates.FLAT_ITEM);
            } else {
                Identifier model = ModelTemplates.FLAT_ITEM.create(
                        dat.item(),
                        TextureMapping.singleSlot(TextureSlot.LAYER0, new Material(dat.layer0())),
                        itemModelGenerators.modelOutput
                );

                itemModelGenerators.itemModelOutput.accept(
                        dat.item(), ItemModelUtils.plainModel(model)
                );
            }
        }
    }

}
