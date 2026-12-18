/*
 * Find unique elements from an array using a Set.
 */
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Q1UniqueElementsWithSet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many integers will you enter? ");
        int count = scanner.nextInt();
        int[] numbers = new int[count];

        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < count; i++) {
            numbers[i] = scanner.nextInt();
        }

        Set<Integer> uniqueNumbers = new LinkedHashSet<>();
        for (int number : numbers) {
            uniqueNumbers.add(number);
        }

        System.out.println("Unique elements: " + uniqueNumbers);
        scanner.close();
    }
}
