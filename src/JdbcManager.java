import java.sql.*;
import java.util.List;

/*
 * Optional MySQL persistence.
 * Add MySQL Connector/J to classpath and configure environment variables:
 * NUTRITION_DB_URL, NUTRITION_DB_USER, NUTRITION_DB_PASSWORD.
 */
public class JdbcManager {
    private String url = System.getenv().getOrDefault("NUTRITION_DB_URL",
            "jdbc:mysql://localhost:3306/food_nutrition");
    private String user = System.getenv().getOrDefault("NUTRITION_DB_USER", "root");
    private String password = System.getenv().getOrDefault("NUTRITION_DB_PASSWORD", "");

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public void createTable() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS nutrition_records (
              id INT AUTO_INCREMENT PRIMARY KEY,
              record_date DATE NOT NULL,
              food_name VARCHAR(100) NOT NULL,
              quantity_grams DOUBLE NOT NULL,
              calories DOUBLE NOT NULL,
              protein DOUBLE NOT NULL,
              carbs DOUBLE NOT NULL,
              fats DOUBLE NOT NULL
            )
            """;
        try (Connection con = connect(); Statement st = con.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    public void insertRecords(List<DailyRecord> records) throws SQLException {
        String sql = "INSERT INTO nutrition_records(record_date,food_name,quantity_grams,calories,protein,carbs,fats) VALUES(?,?,?,?,?,?,?)";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            for (DailyRecord r : records) {
                ps.setDate(1, Date.valueOf(r.getDate()));
                ps.setString(2, r.getFood().getName());
                ps.setDouble(3, r.getQuantityGrams());
                ps.setDouble(4, r.getCalories());
                ps.setDouble(5, r.getProtein());
                ps.setDouble(6, r.getCarbohydrates());
                ps.setDouble(7, r.getFats());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public void displayRecords() throws SQLException {
        String sql = "SELECT id, record_date, food_name, quantity_grams, calories FROM nutrition_records ORDER BY id DESC";
        try (Connection con = connect(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                System.out.printf("#%d | %s | %s | %.1fg | %.1f kcal%n",
                        rs.getInt("id"), rs.getDate("record_date"), rs.getString("food_name"),
                        rs.getDouble("quantity_grams"), rs.getDouble("calories"));
        }
    }

    public void deleteRecord(int id) throws SQLException {
        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement("DELETE FROM nutrition_records WHERE id=?")) {
            ps.setInt(1, id);
            System.out.println("Deleted rows: " + ps.executeUpdate());
        }
    }
}
