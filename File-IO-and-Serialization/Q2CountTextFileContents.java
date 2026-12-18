/*
 * Count the lines, words and characters in a text file.
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Q2CountTextFileContents {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the text file path: ");
        Path file = Path.of(scanner.nextLine());

        try {
            List<String> lines = Files.readAllLines(file);
            int wordCount = 0;
            for (String line : lines) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    wordCount += trimmed.split("\\s+").length;
                }
            }
            String contents = Files.readString(file);
            System.out.println("Lines: " + lines.size());
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + contents.length());
        } catch (IOException exception) {
            System.err.println("Could not read file: " + exception.getMessage());
        }
        scanner.close();
    }
}
