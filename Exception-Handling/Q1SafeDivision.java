/*
 * Divide two numbers entered by the user and handle ArithmeticException.
 */
import java.util.Scanner;

public class Q1SafeDivision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter two integers: ");
        int numerator = scanner.nextInt();
        int denominator = scanner.nextInt();

        try {
            System.out.println("Quotient: " + (numerator / denominator));
        } catch (ArithmeticException exception) {
            System.out.println("Cannot divide by zero.");
        }

        scanner.close();
    }
}
