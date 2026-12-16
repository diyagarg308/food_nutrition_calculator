import java.util.Comparator;

public class FoodComparator {
    public static final Comparator<Food> BY_CALORIES =
            Comparator.comparingDouble(Food::getCalories).thenComparing(Food::getName);
    public static final Comparator<Food> BY_CATEGORY =
            Comparator.comparing((Food f) -> f.getCategory().name()).thenComparing(Food::getName);
}
