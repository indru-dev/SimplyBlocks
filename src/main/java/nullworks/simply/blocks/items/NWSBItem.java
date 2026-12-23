package nullworks.simply.blocks.items;

public class NWSBItem extends NWSBItemInstance<NWSBItem> {

    public NWSBItem(String MOD_ID) { super(MOD_ID); }
    @Override
    public String getGeneratorName() { return "Item"; }

    // This class is basically just NWSBItemInstance,
    // Except can be created by class SimplyItems.

}
