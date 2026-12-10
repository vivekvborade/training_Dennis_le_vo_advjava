/*
 * Swap two numbers without using a third variable.
 */
import java.util.Scanner;

public class Q4SwapWithoutThirdVariable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter two whole numbers: ");
        int first = scanner.nextInt();
        int second = scanner.nextInt();

        first = first ^ second;
        second = first ^ second;
        first = first ^ second;

        System.out.println("After swapping: first = " + first + ", second = " + second);
        scanner.close();
    }
}
