/*
 * Check whether a number is prime.
 */
import java.util.Scanner;

public class Q4PrimeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        boolean isPrime = number >= 2;

        for (int divisor = 2; isPrime && divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                isPrime = false;
            }
        }

        System.out.println(isPrime ? "Prime" : "Not prime");
        scanner.close();
    }
}
