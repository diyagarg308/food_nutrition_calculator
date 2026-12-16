# Testing and Viva Guide

## Test cases
1. View catalogue: should show the eight starter foods and per-100g values.
2. Search food: `app` should match Apple.
3. Add meal: choose Rice (ID 1), enter 150 grams; calories should be 195 kcal.
4. Invalid food ID: should show a validation message and not add a record.
5. Invalid quantity: zero or negative quantity should be rejected.
6. Stream report: enter a threshold and verify only meals at/above it are shown.
7. CSV: use menu option 9 and inspect `data/nutrition_records.csv`.
8. Thread report: option 10 should show thread state and background summary.
9. Wait-notify: option 11 should print a consumer message without hanging.
10. JDBC: test only after MySQL and Connector/J are configured.

## Viva questions to prepare
- Why is `Nutrition` abstract?
- Where is inheritance used?
- What is the difference between `Comparable` and `Comparator`?
- Why use `ArrayList` and `Map` here?
- What does `filter()` do in the Stream API?
- Why use generics in `FoodStore<T>`?
- Why use try-with-resources in file handling?
- What is the difference between `start()` and `run()`?
- Why must shared records be synchronized?
- What is the purpose of `wait()` and `notifyAll()`?
- Why is `PreparedStatement` preferred for parameterized SQL?
