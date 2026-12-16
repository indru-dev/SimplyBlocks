package nullworks.simply.blocks.items.types;

import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import nullworks.simply.blocks.items.SimplyItemInst;
import nullworks.simply.blocks.items.data.SimplyGeneratedItemData;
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
        if (tex0) except2("Texture");
        tex0 = true;
        this.layer0 = Identifier.fromNamespaceAndPath(MODID, "item/" + texture);
        return self();
    }

    /*
    To create a register.
    Because each item has a different amount of textures,
    and has different functions in Data Generation.
     */
    private static List<SimplyGeneratedItemData> registry = new ArrayList<>();
    public static List<SimplyGeneratedItemData> GetRegistry() { return registry; }

    @Override
    public void register(Item item) {
        registry.add(new SimplyGeneratedItemData(item, tex0, layer0, template));
    }

    // Called by datagen.
    public static void generate(ItemModelGenerators itemModelGenerators) {
        if (registry.isEmpty()) return;
        for (SimplyGeneratedItemData dat : registry) {
            if (!(dat.tex0())) {
                itemModelGenerators.generateFlatItem(dat.item(), dat.model());
            } else {
                Identifier model = dat.model().create(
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

    // We need to have some way to assign models.
    // Because under flat items there are also handheld, macelike, rod items, etc.
    ModelTemplate template = ModelTemplates.FLAT_ITEM;
    boolean template_changed = false; // Default model

    // Getter by convention
    public ModelTemplate GetModelTemplate() { return template; }

    public SimplyFlatItem isHandheld() {
        if (this.template_changed) except2("Model");
        else {
            this.template = ModelTemplates.FLAT_HANDHELD_ITEM;
            this.template_changed = true;
        }
        return self();
    }

    public SimplyFlatItem isMace() {
        if (this.template_changed) except2("Model");
        else {
            this.template = ModelTemplates.FLAT_HANDHELD_MACE_ITEM;
            this.template_changed = true;
        }
        return self();
    }

    public SimplyFlatItem isRod() {
        if (this.template_changed) except2("Model");
        else {
            this.template = ModelTemplates.FLAT_HANDHELD_ROD_ITEM;
            this.template_changed = true;
        }
        return self();
    }
    // That was very boring to write lol
    // Hope I don't get more of those...
    // *subtle foreshadowing*

}
