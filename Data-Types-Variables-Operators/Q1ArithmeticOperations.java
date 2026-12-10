/*
 * Read two numbers and print their sum, difference, product, quotient and remainder.
 */
import java.util.Scanner;

public class Q1ArithmeticOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        double first = scanner.nextDouble();
        double second = scanner.nextDouble();

        System.out.println("Sum: " + (first + second));
        System.out.println("Difference: " + (first - second));
        System.out.println("Product: " + (first * second));

        if (second != 0) {
            System.out.println("Quotient: " + (first / second));
            System.out.println("Remainder: " + (first % second));
        } else {
            System.out.println("Quotient: undefined (cannot divide by zero)");
            System.out.println("Remainder: undefined (cannot divide by zero)");
        }

        scanner.close();
    }
}
