import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final FoodManager foodManager = new FoodManager();
    private static final NutritionCalculator calculator = new NutritionCalculator();
    private static final FoodStore<Food> genericFoodStore = new FoodStore<>();

    private static final NutritionTarget target =
            new NutritionTarget(2000, 60, 250, 70);

    private static FileManager fileManager;

    public static void main(String[] args) {

        try {
            fileManager = new FileManager();
        } catch (IOException e) {
            System.out.println("Could not initialize data folder: " + e.getMessage());
        }

        for (Food food : foodManager.getAll()) {
            genericFoodStore.add(food);
        }

        System.out.println("========================================");
        System.out.println("       FOOD NUTRITION CALCULATOR");
        System.out.println("========================================");

        boolean running = true;

        while (running) {

            showMenu();

            int choice = readInt("Enter choice: ");

            try {

                switch (choice) {

                    case 1:
                        System.out.println("\n--- FOOD CATALOGUE ---");
                        showFoods(foodManager.getAll());
                        break;

                    case 2:
                        searchFood();
                        break;

                    case 3:
                        addFood();
                        break;

                    case 4:
                        addMeal();
                        break;

                    case 5:
                        showSummary();
                        break;

                    case 6:
                        compareTargets();
                        break;

                    case 7:
                        showStreamReport();
                        break;

                    case 8:
                        showCollectionsDemo();
                        break;

                    case 9:
                        saveAndViewFile();
                        break;

                    case 10:
                        runBackgroundReport();
                        break;

                    case 11:
                        runWaitNotifyDemo();
                        break;

                    case 12:
                        jdbcMenu();
                        break;

                    case 0:
                        running = false;
                        System.out.println("Thank you for using Food Nutrition Calculator!");
                        break;

                    default:
                        System.out.println("Please select a valid option.");
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

            }

            if (running && choice >= 1 && choice <= 12) {
                System.out.println("\nOperation completed.");
                System.out.println("----------------------------------------");
            }
        }
    }

    private static void showMenu() {

        System.out.println("\n--------------- MAIN MENU ---------------");

        System.out.println("1. View food catalogue");
        System.out.println("2. Search food");
        System.out.println("3. Add a new food");
        System.out.println("4. Add meal record");
        System.out.println("5. View nutrition summary");
        System.out.println("6. Compare with daily targets");
        System.out.println("7. Stream API report");
        System.out.println("8. Collections & Generics demo");
        System.out.println("9. Save / View CSV records");
        System.out.println("10. Generate background-thread report");
        System.out.println("11. Wait-Notify producer-consumer demo");
        System.out.println("12. Optional MySQL JDBC menu");
        System.out.println("0. Exit");
    }

    private static void showFoods(List<Food> foods) {

        if (foods.isEmpty()) {
            System.out.println("No food available.");
            return;
        }

        System.out.println("\nID   FOOD               CATEGORY     PER 100g");

        for (Food f : foods) {
            f.displayDetails();
        }
    }

    private static void searchFood() {

        System.out.println("\n--- SEARCH FOOD ---");

        String key = readLine("Enter food name to search: ");

        List<Food> matches = foodManager.search(key);

        if (matches.isEmpty()) {

            System.out.println("No matching food found.");

        } else {

            System.out.println("\nSearch results found: " + matches.size());

            showFoods(matches);
        }
    }

    private static void addFood() throws CustomException {

        System.out.println("\n--- ADD NEW FOOD ---");

        int id = readInt("New food ID: ");

        String name = readLine("Food name: ");

        FoodCategory category;

        try {

            category = FoodCategory.valueOf(
                    readLine("Category (GRAIN/FRUIT/VEGETABLE/DAIRY/PROTEIN/OTHER): ")
                            .toUpperCase(Locale.ROOT)
            );

        } catch (IllegalArgumentException e) {

            throw new CustomException("Unknown category.");
        }

        double calories = readDouble("Calories per 100g: ");
        double protein = readDouble("Protein per 100g: ");
        double carbs = readDouble("Carbohydrates per 100g: ");
        double fats = readDouble("Fats per 100g: ");

        if (calories < 0 || protein < 0 || carbs < 0 || fats < 0) {
            throw new CustomException("Nutrition values cannot be negative.");
        }

        Food food = new Food(id, name, category, calories, protein, carbs, fats);

        foodManager.addFood(food);

        System.out.println("\nFood added successfully!");

        System.out.println("Added Food Details:");

        food.displayDetails();
    }

    private static void addMeal() throws CustomException {

        System.out.println("\n--- ADD MEAL ---");

        showFoods(foodManager.getAll());

        int id = readInt("Enter food ID: ");

        Food food = foodManager.findById(id);

        if (food == null) {
            throw new CustomException("Food ID does not exist.");
        }

        double quantity = readDouble("Quantity in grams: ");

        LocalDate date;

        String dateText = readLine("Date (YYYY-MM-DD, blank for today): ");

        try {

            date = dateText.isBlank()
                    ? LocalDate.now()
                    : LocalDate.parse(dateText);

        } catch (Exception e) {

            throw new CustomException("Date must be in YYYY-MM-DD format.");
        }

        DailyRecord record = new DailyRecord(food, quantity, date);

        calculator.addRecord(record);

        System.out.println("\nMeal recorded successfully!");

        System.out.println(record);
    }

    private static void showSummary() {

        System.out.println("\n--- NUTRITION SUMMARY ---");

        List<DailyRecord> records = calculator.getRecords();

        if (records.isEmpty()) {

            System.out.println("No meal records yet.");

            return;
        }

        System.out.print(calculator.buildReport());

        System.out.println("\n--- INDIVIDUAL MEALS ---");

        records.forEach(System.out::println);

        System.out.println("\n--- CALORIES BY FOOD ---");

        calculator.caloriesByFood().forEach((name, calories) ->
                System.out.printf("%-18s %.1f kcal%n", name, calories)
        );
    }

    private static void compareTargets() {

        double[] t = calculator.getTotals();

        System.out.println("\n--- DAILY TARGET COMPARISON ---");

        compare("Calories", t[0], target.getCalories(), "kcal");
        compare("Protein", t[1], target.getProtein(), "g");
        compare("Carbs", t[2], target.getCarbs(), "g");
        compare("Fats", t[3], target.getFats(), "g");

    }

    private static void compare(
            String label,
            double actual,
            double goal,
            String unit
    ) {

        System.out.printf(
                "%-10s %.1f / %.1f %s (%s)%n",
                label,
                actual,
                goal,
                unit,
                actual <= goal ? "within target" : "above target"
        );
    }

    private static void showStreamReport() {

        System.out.println("\n--- STREAM API REPORT ---");

        double threshold = readDouble(
                "Minimum calories per meal to display: "
        );

        List<DailyRecord> result =
                calculator.highCalorieMeals(threshold);

        System.out.println("Matching meals: " + result.size());

        result.stream()
                .map(DailyRecord::toString)
                .forEach(System.out::println);

        long distinctFoods = calculator.getRecords()
                .stream()
                .map(r -> r.getFood().getName())
                .distinct()
                .count();

        System.out.println("Distinct foods recorded: " + distinctFoods);
    }

    private static void showCollectionsDemo() {

        System.out.println("\n--- COLLECTIONS / GENERICS DEMO ---");

        System.out.println("\nFoods sorted by name:");

        foodManager.sortedByName()
                .forEach(f -> System.out.println(f.getName()));

        System.out.println("\nFoods sorted by calories:");

        foodManager.sortedByCalories()
                .forEach(f ->
                        System.out.printf(
                                "%s - %.1f kcal%n",
                                f.getName(),
                                f.getCalories()
                        )
                );

        Set<String> names = foodManager.getUniqueFoodNames();

        System.out.println("\nTreeSet unique names: " + names);

        Queue<String> history = new LinkedList<>();

        history.offer("View catalogue");
        history.offer("Add meal");
        history.offer("View report");

        System.out.println("Queue processing: " + history.poll());

        System.out.println(
                "Generic FoodStore size: " + genericFoodStore.size()
        );

        Iterator<Food> iterator = foodManager.getAll().iterator();

        System.out.print("Iterator traversal: ");

        while (iterator.hasNext()) {
            System.out.print(iterator.next().getName() + " ");
        }

        System.out.println();
    }

    private static void saveAndViewFile() throws IOException {

        if (fileManager == null) {

            System.out.println("File manager is unavailable.");

            return;
        }

        fileManager.saveRecords(calculator.getRecords());

        System.out.println(
                "Records saved to: " +
                fileManager.getFilePath().toAbsolutePath()
        );

        fileManager.displaySavedRecords();
    }

    private static void runBackgroundReport()
            throws InterruptedException {

        System.out.println("\n--- MULTITHREADING REPORT ---");

        Thread reportThread = new Thread(
                new NutritionThread(calculator.getRecords()),
                "Nutrition-Report-Thread"
        );

        System.out.println(
                "Thread state before start: " + reportThread.getState()
        );

        reportThread.start();

        reportThread.join();

        System.out.println(
                "Thread state after join: " + reportThread.getState()
        );
    }

    private static void runWaitNotifyDemo()
            throws InterruptedException {

        System.out.println("\n--- WAIT NOTIFY DEMO ---");

        ReportQueue queue = new ReportQueue();

        Thread consumer = new Thread(() -> {

            try {

                String item = queue.consume();

                System.out.println("[Consumer] Received: " + item);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }

        }, "Report-Consumer");

        consumer.start();

        Thread.sleep(300);

        queue.produce("Nutrition summary is ready");

        consumer.join();

        queue.finish();

        System.out.println("Producer-consumer demonstration completed.");
    }

    private static void jdbcMenu() {

        System.out.println("\n--- MYSQL JDBC MENU ---");

        System.out.println("1. Create table and insert current records");
        System.out.println("2. Display database records");
        System.out.println("3. Delete database record by ID");

        int choice = readInt("JDBC choice: ");

        JdbcManager jdbc = new JdbcManager();

        try {

            switch (choice) {

                case 1:
                    jdbc.createTable();
                    jdbc.insertRecords(calculator.getRecords());
                    System.out.println("Database insert completed.");
                    break;

                case 2:
                    jdbc.displayRecords();
                    break;

                case 3:
                    jdbc.deleteRecord(readInt("Record ID: "));
                    break;

                default:
                    System.out.println("Invalid JDBC option.");
            }

        } catch (Exception e) {

            System.out.println(
                    "JDBC unavailable. Check MySQL, database setup and driver."
            );

            System.out.println("Details: " + e.getMessage());
        }
    }

    private static int readInt(String prompt) {

        while (true) {

            try {

                System.out.print(prompt);

                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {

        while (true) {

            try {

                System.out.print(prompt);

                double value = Double.parseDouble(sc.nextLine().trim());

                if (!Double.isFinite(value)) {
                    throw new NumberFormatException();
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readLine(String prompt) {

        System.out.print(prompt);

        return sc.nextLine().trim();
    }
}