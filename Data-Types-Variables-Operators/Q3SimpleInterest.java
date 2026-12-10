/*
 * Calculate simple interest from principal, rate and years.
 */
import java.util.Scanner;

public class Q3SimpleInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal, rate, and years: ");
        double principal = scanner.nextDouble();
        double rate = scanner.nextDouble();
        double years = scanner.nextDouble();

        double simpleInterest = principal * rate * years / 100;
        System.out.println("Simple interest: " + simpleInterest);

        scanner.close();
    }
}
