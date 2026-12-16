import java.time.LocalDate;
import java.time.DayOfWeek;

public class DailyRecord {
    private final Food food;
    private final double quantityGrams;
    private final LocalDate date;
    private final Nutrition nutrition;

    public DailyRecord(Food food, double quantityGrams, LocalDate date) {
        if (food == null || date == null) throw new IllegalArgumentException("Food and date are required.");
        if (quantityGrams <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        this.food = food;
        this.quantityGrams = quantityGrams;
        this.date = date;
        this.nutrition = food.calculateFor(quantityGrams);
    }

    public Food getFood() { return food; }
    public double getQuantityGrams() { return quantityGrams; }
    public LocalDate getDate() { return date; }
    public DayOfWeek getDay() { return date.getDayOfWeek(); }
    public double getCalories() { return nutrition.getCalories(); }
    public double getProtein() { return nutrition.getProtein(); }
    public double getCarbohydrates() { return nutrition.getCarbohydrates(); }
    public double getFats() { return nutrition.getFats(); }

    public String toCsv() {
        return date + "," + food.getId() + "," + csvSafe(food.getName()) + "," +
                quantityGrams + "," + getCalories() + "," + getProtein() + "," +
                getCarbohydrates() + "," + getFats();
    }

    private String csvSafe(String value) { return value.replace(",", " "); }

    @Override
    public String toString() {
        return String.format("%s | %-16s | %.1fg | %.1f kcal | P %.1fg C %.1fg F %.1fg",
                date, food.getName(), quantityGrams, getCalories(), getProtein(),
                getCarbohydrates(), getFats());
    }
}
