/*
 * Find the largest and smallest element in an array.
 */
import java.util.Scanner;

public class Q2LargestAndSmallest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();
        if (size <= 0) {
            System.out.println("Array size must be positive.");
            scanner.close();
            return;
        }

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        int smallest = numbers[0];
        int largest = numbers[0];
        for (int number : numbers) {
            if (number < smallest) smallest = number;
            if (number > largest) largest = number;
        }

        System.out.println("Smallest: " + smallest);
        System.out.println("Largest: " + largest);
        scanner.close();
    }
}
