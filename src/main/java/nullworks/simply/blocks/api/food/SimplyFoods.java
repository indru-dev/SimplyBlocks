package nullworks.simply.blocks.api.food;

import net.minecraft.world.food.FoodProperties;


// This class is a simple abstraction over FoodProperties.
public class SimplyFoods {

    public NWSBFoodDataInstance alwaysEdible() {
        return new NWSBFoodDataInstance(NWSBFoodDataInstance.DataType.EDIBLE, 0);
    }

    public NWSBFoodDataInstance nutrition(int value) {
        return new NWSBFoodDataInstance(NWSBFoodDataInstance.DataType.NUTRITION, (float) value);
    }

    public NWSBFoodDataInstance saturation(float modifier) {
        return new NWSBFoodDataInstance(NWSBFoodDataInstance.DataType.SATURATION, modifier);
    }

    // The rest is handhled in NWSBFoodDataInstance class.

}
