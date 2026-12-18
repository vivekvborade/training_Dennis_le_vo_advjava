/*
 * Find the largest number in a list using Collections.max.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Q4LargestWithCollectionsMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.print("How many numbers will you enter? ");
        int count = scanner.nextInt();
        if (count <= 0) {
            System.out.println("Enter at least one number.");
            scanner.close();
            return;
        }

        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < count; i++) {
            numbers.add(scanner.nextInt());
        }

        System.out.println("Largest number: " + Collections.max(numbers));
        scanner.close();
    }
}
