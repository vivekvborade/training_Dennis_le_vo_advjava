/*
 * List all .java files in a folder using Files.walk.
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.stream.Stream;

public class Q4ListJavaFiles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter folder path: ");
        Path folder = Path.of(scanner.nextLine());

        try (Stream<Path> paths = Files.walk(folder)) {
            paths.filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".java"))
                    .forEach(System.out::println);
        } catch (IOException exception) {
            System.err.println("Could not list Java files: " + exception.getMessage());
        }
        scanner.close();
    }
}
