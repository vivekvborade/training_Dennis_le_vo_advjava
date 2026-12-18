/*
 * Write 5 lines of text to a file and read them back.
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Q1WriteAndReadLines {
    public static void main(String[] args) {
        Path file = Path.of("practice-lines.txt");
        List<String> lines = List.of(
                "Java file I/O practice",
                "This is line two.",
                "Files can store text.",
                "Java can read the text back.",
                "End of the five lines.");

        try {
            Files.write(file, lines);
            System.out.println("File contents:");
            for (String line : Files.readAllLines(file)) {
                System.out.println(line);
            }
        } catch (IOException exception) {
            System.err.println("File operation failed: " + exception.getMessage());
        }
    }
}
