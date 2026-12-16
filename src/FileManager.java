import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileManager {
    private final Path file = Paths.get("data", "nutrition_records.csv");

    public FileManager() throws IOException {
        Files.createDirectories(file.getParent());
        if (Files.notExists(file)) {
            try (BufferedWriter writer = Files.newBufferedWriter(file)) {
                writer.write("date,foodId,food,quantityGrams,calories,protein,carbs,fats");
                writer.newLine();
            }
        }
    }

    public void saveRecords(List<DailyRecord> records) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            for (DailyRecord record : records) {
                writer.write(record.toCsv());
                writer.newLine();
            }
        }
    }

    public void displaySavedRecords() throws IOException {
        System.out.println("\n--- SAVED CSV RECORDS ---");
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) System.out.println(line);
        }
    }

    public Path getFilePath() { return file; }
}
