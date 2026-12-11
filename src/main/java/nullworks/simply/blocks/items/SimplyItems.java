package nullworks.simply.blocks.items;

public class SimplyItems {

    // Mod ID Constructor
    String modid;
    public SimplyItems(String ModID) {
        this.modid = ModID;
    }

    public static SimplyItems newItemList(String ModID) {
        return new SimplyItems(ModID);
    }

    // Fluent API Start
    public SimplyItemsBase newItem() {
        // Backend handles the rest.
        return new SimplyItemsBase(modid);
    }

}
