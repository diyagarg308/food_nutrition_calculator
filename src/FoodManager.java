import java.util.*;

public class FoodManager {
    private final List<Food> foods = new ArrayList<>();
    private final Map<Integer, Food> byId = new LinkedHashMap<>();
    private final Set<String> uniqueNames = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

    public FoodManager() {
        addInitial(new Food(1, "Rice", FoodCategory.GRAIN, 130, 2.7, 28.0, 0.3));
        addInitial(new Food(2, "Apple", FoodCategory.FRUIT, 52, 0.3, 13.8, 0.2));
        addInitial(new Food(3, "Banana", FoodCategory.FRUIT, 89, 1.1, 22.8, 0.3));
        addInitial(new Food(4, "Milk", FoodCategory.DAIRY, 61, 3.2, 4.8, 3.3));
        addInitial(new Food(5, "Paneer", FoodCategory.PROTEIN, 265, 18.3, 1.2, 20.8));
        addInitial(new Food(6, "Broccoli", FoodCategory.VEGETABLE, 34, 2.8, 6.6, 0.4));
        addInitial(new Food(7, "Oats", FoodCategory.GRAIN, 389, 16.9, 66.3, 6.9));
        addInitial(new Food(8, "Almonds", FoodCategory.OTHER, 579, 21.2, 21.6, 49.9));
    }

    private void addInitial(Food food) {
        foods.add(food); byId.put(food.getId(), food); uniqueNames.add(food.getName());
    }

    public List<Food> getAll() { return new ArrayList<>(foods); }
    public Food findById(int id) { return byId.get(id); }

    public List<Food> search(String keyword) {
        String key = keyword.toLowerCase(Locale.ROOT);
        List<Food> result = new ArrayList<>();
        for (Food food : foods)
            if (food.getName().toLowerCase(Locale.ROOT).contains(key)) result.add(food);
        return result;
    }

    public void addFood(Food food) throws CustomException {
        if (food.getName().isBlank()) throw new CustomException("Food name cannot be empty.");
        if (byId.containsKey(food.getId())) throw new CustomException("Food ID already exists.");
        if (!uniqueNames.add(food.getName())) throw new CustomException("Food name already exists.");
        foods.add(food); byId.put(food.getId(), food);
    }

    public List<Food> sortedByName() {
        List<Food> copy = getAll();
        Collections.sort(copy); // Comparable
        return copy;
    }

    public List<Food> sortedByCalories() {
        List<Food> copy = getAll();
        copy.sort(FoodComparator.BY_CALORIES); // Comparator
        return copy;
    }

    public Set<String> getUniqueFoodNames() { return new LinkedHashSet<>(uniqueNames); }
}
