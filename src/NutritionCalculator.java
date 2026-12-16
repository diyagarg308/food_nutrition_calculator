import java.util.*;

public class NutritionCalculator {
    private final List<DailyRecord> records = new ArrayList<>();
    private final double[][] weeklyNutrition = new double[7][4];
    private final Object lock = new Object();

    public void addRecord(DailyRecord record) {
        synchronized (lock) {
            records.add(record);
            int dayIndex = record.getDay().getValue() - 1;
            weeklyNutrition[dayIndex][0] += record.getCalories();
            weeklyNutrition[dayIndex][1] += record.getProtein();
            weeklyNutrition[dayIndex][2] += record.getCarbohydrates();
            weeklyNutrition[dayIndex][3] += record.getFats();
        }
    }

    public List<DailyRecord> getRecords() {
        synchronized (lock) { return new ArrayList<>(records); }
    }

    public double[] getTotals() {
        synchronized (lock) {
            double[] totals = new double[4];
            for (DailyRecord r : records) {
                totals[0] += r.getCalories(); totals[1] += r.getProtein();
                totals[2] += r.getCarbohydrates(); totals[3] += r.getFats();
            }
            return totals;
        }
    }

    public double[][] getWeeklyNutrition() {
        synchronized (lock) {
            double[][] copy = new double[7][4];
            for (int i = 0; i < 7; i++) copy[i] = weeklyNutrition[i].clone();
            return copy;
        }
    }

    public String buildReport() {
        double[] t = getTotals();
        StringBuilder out = new StringBuilder("\n========= NUTRITION SUMMARY =========\n");
        out.append(String.format(Locale.US, "Calories: %.1f kcal%nProtein: %.1f g%nCarbs: %.1f g%nFats: %.1f g%n",
                t[0], t[1], t[2], t[3]));
        out.append("Meals recorded: ").append(getRecords().size()).append('\n');
        return out.toString();
    }

    public List<DailyRecord> highCalorieMeals(double threshold) {
        return getRecords().stream().filter(r -> r.getCalories() >= threshold)
                .sorted(Comparator.comparingDouble(DailyRecord::getCalories).reversed()).toList();
    }

    public Map<String, Double> caloriesByFood() {
        Map<String, Double> result = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (DailyRecord r : getRecords())
            result.merge(r.getFood().getName(), r.getCalories(), Double::sum);
        return result;
    }
}
