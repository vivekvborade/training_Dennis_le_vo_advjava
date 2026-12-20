import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

class Counting {
    public static void main(String[] args) {
        Path file = Paths.get("Mytext.txt");

        int charCount = 0;
        int wordCount = 0;
        int lineCount = 0;

        try (BufferedReader read = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = read.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Total lines: " + lineCount);
        System.out.println("Total words: " + wordCount);
        System.out.println("Total characters: " + charCount);
        
    }
}