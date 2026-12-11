package nullworks.simply.blocks.api;

import nullworks.simply.blocks.templates.SimplyItemBase;
import org.jetbrains.annotations.NotNull;

public class SimplyItems {

    String modid;
    public SimplyItems(@NotNull String ModID) {
        modid = ModID;
    }
    public static void init() {}

    public SimplyItemBase newItem() {
        return new SimplyItemBase(modid);
    }

    public static SimplyItems newItemList(String ModID) {
        return new SimplyItems(ModID);
    }

}
