/*
 * Count how many even and odd numbers are in an array.
 */
import java.util.Scanner;

public class Q4CountEvenAndOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();
        if (size < 0) {
            System.out.println("Array size cannot be negative.");
            scanner.close();
            return;
        }

        int evenCount = 0;
        int oddCount = 0;
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            int number = scanner.nextInt();
            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even numbers: " + evenCount);
        System.out.println("Odd numbers: " + oddCount);
        scanner.close();
    }
}
