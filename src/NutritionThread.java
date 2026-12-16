import java.util.List;

public class NutritionThread implements Runnable {
    private final List<DailyRecord> records;

    public NutritionThread(List<DailyRecord> records) {
        this.records = records;
    }

    @Override
    public void run() {
        double calories = records.stream().mapToDouble(DailyRecord::getCalories).sum();
        System.out.printf("[Background Report] Processed %d meal records. Total = %.1f kcal%n",
                records.size(), calories);
    }
}
