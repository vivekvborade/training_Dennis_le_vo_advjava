/*
 * Check whether a number is even or odd, and positive, negative or zero.
 */
import java.util.Scanner;

public class Q1NumberClassification {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        System.out.println(number % 2 == 0 ? "Even" : "Odd");
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }

        scanner.close();
    }
}
