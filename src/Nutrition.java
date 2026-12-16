public abstract class Nutrition {
    private final double calories;
    private final double protein;
    private final double carbohydrates;
    private final double fats;

    protected Nutrition(double calories, double protein, double carbohydrates, double fats) {
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fats = fats;
    }

    public double getCalories() { return calories; }
    public double getProtein() { return protein; }
    public double getCarbohydrates() { return carbohydrates; }
    public double getFats() { return fats; }

    public abstract Nutrition calculateFor(double quantityGrams);
}
