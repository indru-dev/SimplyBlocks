package nullworks.simply.blocks.items.data;

import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.world.item.Item;

public record NWSBItemModelData(
        Item item,
        int top,
        ModelTemplate model,
        TextureMapping layers
) {
}
