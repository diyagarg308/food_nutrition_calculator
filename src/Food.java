import java.util.Locale;

public class Food extends Nutrition implements NutritionOperations, Comparable<Food> {
    private final int id;
    private final String name;
    private final FoodCategory category;

    public Food(int id, String name, FoodCategory category,
                double calories, double protein, double carbs, double fats) {
        super(calories, protein, carbs, fats);
        this.id = id;
        this.name = name.trim();
        this.category = category;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public FoodCategory getCategory() { return category; }

    @Override
    public Nutrition calculateFor(double quantityGrams) {
        if (quantityGrams <= 0) throw new IllegalArgumentException("Quantity must be greater than zero.");
        double factor = quantityGrams / 100.0;
        return new Nutrition(getCalories() * factor, getProtein() * factor,
                getCarbohydrates() * factor, getFats() * factor) {
            @Override public Nutrition calculateFor(double ignored) { return this; }
        };
    }

    @Override
    public void displayDetails() {
        System.out.printf(Locale.US, "%-4d %-18s %-12s %7.1f kcal | P %.1fg C %.1fg F %.1fg%n",
                id, name, category, getCalories(), getProtein(), getCarbohydrates(), getFats());
    }

    @Override
    public int compareTo(Food other) {
        return this.name.compareToIgnoreCase(other.name);
    }
}
