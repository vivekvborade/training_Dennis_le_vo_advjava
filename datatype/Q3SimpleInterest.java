import java.util.Scanner;

public class Q3SimpleInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = scanner.nextDouble();

        System.out.print("Enter time (in years): ");
        double years = scanner.nextDouble();

        double simpleInterest = (principal * rate * years) / 100.0;
        double totalAmount = principal + simpleInterest;

        System.out.printf("Simple Interest: %.2f%n", simpleInterest);
        System.out.printf("Total Amount: %.2f%n", totalAmount);

        scanner.close();
    }
}
