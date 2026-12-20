import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Appending {

    public static void main(String[] args) {
        Path employeesFile = Paths.get("employees.txt");
        List<String> newNames = List.of(
                "Atul",
                "Adrian"
        );

        try {
            System.out.println("=== Existing employees.txt ===");
            displayFile(employeesFile);

            try (BufferedWriter writer = Files.newBufferedWriter(
                    employeesFile,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.APPEND)) {
                for (String name : newNames) {
                    writer.newLine();
                    writer.write(name);
                }
            }

            System.out.println("=== Updated employees.txt ===");
            displayFile(employeesFile);

        } catch (IOException e) {
            System.err.println("Error with employees.txt: " + e.getMessage());
        }
    }

    private static void displayFile(Path path) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}