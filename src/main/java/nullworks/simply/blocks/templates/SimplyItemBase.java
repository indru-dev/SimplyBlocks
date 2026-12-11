package nullworks.simply.blocks.templates;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import nullworks.simply.blocks.methods.SimplyItemsHelper;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import static nullworks.simply.blocks.methods.SimplyItemsHelper.genItemID;
import static nullworks.simply.blocks.methods.SimplyItemsHelper.registerItem;

public class SimplyItemBase {

    private String ModID;
    private String ID;
    private String NAME;

    public SimplyItemBase(String ID) {
        this.ModID = ID;
    }

    // Setters
    public SimplyItemBase name(@NotNull String Name) {
        this.NAME = Name;
        return this;
    }

    public SimplyItemBase id(@NotNull String id) {
        this.ID = id;
        return this;
    }

    // Getters
    public String GetID() { return ID; }
    public String GetName() { return NAME; }

    private static List<Item> register = new ArrayList<>();
    public static List<Item> GetRegistries() { return register; }

    // Registration
    public Item create() {

        if (NAME.isBlank())
            throw new IllegalStateException("[SimplyItems] NAME field of Item from Mod: " + ModID + " :is invalid.");
        if (ID.isBlank())
            throw new IllegalStateException("[SimplyItems] ID field of Item from Mod: " + ModID + " :is invalid.");

        Item item = registerItem(
                genItemID(ModID, ID),
                Item::new,
                new Item.Properties()
        );
        register.add(item);
        return item;
    }

}
