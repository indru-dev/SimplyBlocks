package nullworks.simply.blocks.items;


import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

// A Holder class for items.
public class SimplyItem {

    public SimplyItem(Item item) {
        this.item = item;
    }

    private Item item;
    public Item get() { return item; }

    // We provide some after-registration functionality.

    /*
    Fuel
     */
    public void fuel(ResolvableInt burntime, ResolvableFloat multiplier) {
        DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
            modifyContext.modify(item, ((builder, provider, item) -> builder.set(
                    DataComponents.COOKING_FUEL,
                    new CookingFuel(burntime, multiplier)
            )));
        });
    }
    // Substitute for context providers.
    public void fuel(
            ResourceKey<ContextIntProvider> burntime,
            ResourceKey<ContextFloatProvider> multiplier
    ) {
        fuel(
                ResolvableInt.fromKey(burntime),
                ResolvableFloat.fromKey(multiplier)
        );
    }

    /*
    Compostable
     */
    public void compostable(ResolvableInt layers) {
        DefaultItemComponentEvents.MODIFY.register(modifyContext -> {
            modifyContext.modify(item, ((builder, provider, item1) -> builder.set(
                    DataComponents.COMPOSTABLE,
                    new Compostable(layers)
            )));
        });
    }
    // For ContextIntProvider
    public void compostable(ResourceKey<ContextIntProvider> layers) {
        compostable(ResolvableInt.fromKey(layers));
    }

}
