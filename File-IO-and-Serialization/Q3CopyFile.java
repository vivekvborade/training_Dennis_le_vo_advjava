/*
 * Copy one file to another using Files.copy.
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Q3CopyFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter source file path: ");
        Path source = Path.of(scanner.nextLine());
        System.out.print("Enter destination file path: ");
        Path destination = Path.of(scanner.nextLine());

        try {
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied to: " + destination.toAbsolutePath());
        } catch (IOException exception) {
            System.err.println("Could not copy file: " + exception.getMessage());
        }
        scanner.close();
    }
}
