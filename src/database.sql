CREATE DATABASE IF NOT EXISTS food_nutrition;
USE food_nutrition;

CREATE TABLE IF NOT EXISTS nutrition_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    record_date DATE NOT NULL,
    food_name VARCHAR(100) NOT NULL,
    quantity_grams DOUBLE NOT NULL,
    calories DOUBLE NOT NULL,
    protein DOUBLE NOT NULL,
    carbs DOUBLE NOT NULL,
    fats DOUBLE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
