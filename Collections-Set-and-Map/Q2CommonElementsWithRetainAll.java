/*
 * Find common elements between two lists using retainAll.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q2CommonElementsWithRetainAll {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> firstList = readList(scanner, "first");
        List<Integer> secondList = readList(scanner, "second");

        firstList.retainAll(secondList);
        System.out.println("Common elements: " + firstList);
        scanner.close();
    }

    private static List<Integer> readList(Scanner scanner, String label) {
        System.out.print("How many numbers are in the " + label + " list? ");
        int count = scanner.nextInt();
        List<Integer> numbers = new ArrayList<>();
        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < count; i++) {
            numbers.add(scanner.nextInt());
        }
        return numbers;
    }
}
