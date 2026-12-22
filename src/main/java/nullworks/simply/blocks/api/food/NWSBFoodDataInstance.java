package nullworks.simply.blocks.api.food;

import net.minecraft.world.food.FoodProperties;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

public class NWSBFoodDataInstance {

    // These are all internally handled by the SimplyFoods class.
    // This class is very messy,
    // But it makes the API extremely linear for the user.
    public enum DataType {
        EDIBLE,
        NUTRITION,
        SATURATION
    }

    public NWSBFoodDataInstance(DataType type, float value) {

        switch(type) {
            case DataType.EDIBLE:
                isEdible = true;
                isEdibleAssigned = true;
                break;
            case DataType.NUTRITION:
                nutrition = (int) value;
                nutritionAssigned = true;
                break;
            case DataType.SATURATION:
                saturation = value;
                saturationAssigned = true;
                break;
            default:
                throw new IllegalArgumentException("DataType provided to SimplyBlocks FoodInstance constructor is invalid. This is an internal dev issue, not your fault.");
        }

    }

    public boolean isEdible = false;
    public int nutrition = 0;
    public float saturation = 0.0F;

    // We make sure to not let duplicate calls on the fluent API.
    private boolean isEdibleAssigned = false;
    private boolean nutritionAssigned = false;
    private boolean saturationAssigned = false;

    // We continue the rest of the Fluent API.
    public NWSBFoodDataInstance alwaysEdible() {
        status(isEdibleAssigned, ".alwaysEdible()");
        isEdible = true;
        isEdibleAssigned = true;
        return this;
    }

    public NWSBFoodDataInstance nutrition(int value) {
        status(nutritionAssigned, ".nutrition(int)");
        nutrition = value;
        nutritionAssigned = true;
        return this;
    }

    public NWSBFoodDataInstance saturation(float modifier) {
        status(saturationAssigned, ".saturation(float)");
        saturation = modifier;
        saturationAssigned = true;
        return this;
    }

    // A little helper function.
    private static void status(boolean bool, String function) {
        if (bool) throw new IllegalStateException(function + " is called twice on an instance of SimplyBlocks FoodDataInstance.");
    }

    // This class is read and handled by SimplyItemInst.
    // But, to keep the API versatile, we return a standard FoodProperties.
    // So that it doesn't limit the user from using this API.
    public FoodProperties buildProperties() {
        FoodProperties.Builder builder = new FoodProperties.Builder();

        builder.nutrition(nutrition).saturationModifier(saturation);
        if (isEdible) builder.alwaysEdible();

        return builder.build();
    }

}
