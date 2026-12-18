/*
 * Remove duplicate elements from a list while keeping order.
 */
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;

public class Q5RemoveDuplicatesKeepOrder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> items = new ArrayList<>();

        System.out.print("How many items will you enter? ");
        int count = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter " + count + " items:");
        for (int i = 0; i < count; i++) {
            items.add(scanner.nextLine());
        }

        List<String> uniqueItems = new ArrayList<>(new LinkedHashSet<>(items));
        System.out.println("Without duplicates: " + uniqueItems);
        scanner.close();
    }
}
