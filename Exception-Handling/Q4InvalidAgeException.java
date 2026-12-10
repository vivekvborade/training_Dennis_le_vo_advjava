/*
 * Create a custom exception InvalidAgeException and throw it when age < 18.
 */
import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class Q4InvalidAgeException {
    private static void verifyAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        try {
            verifyAge(age);
            System.out.println("Age is valid.");
        } catch (InvalidAgeException exception) {
            System.out.println("Invalid age: " + exception.getMessage());
        }

        scanner.close();
    }
}
