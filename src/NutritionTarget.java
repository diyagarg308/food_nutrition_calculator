public class NutritionTarget {
    private double calories, protein, carbs, fats;

    public NutritionTarget(double calories, double protein, double carbs, double fats) {
        update(calories, protein, carbs, fats);
    }

    public void update(double calories, double protein, double carbs, double fats) {
        if (calories <= 0 || protein < 0 || carbs < 0 || fats < 0)
            throw new IllegalArgumentException("Targets must be positive (macros may be zero).");
        this.calories = calories; this.protein = protein; this.carbs = carbs; this.fats = fats;
    }

    public double getCalories() { return calories; }
    public double getProtein() { return protein; }
    public double getCarbs() { return carbs; }
    public double getFats() { return fats; }
}
