/*
 * Use a PriorityQueue to print numbers from smallest to largest.
 */
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class Q3PriorityQueueAscending {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Integer> numbers = new PriorityQueue<>();

        System.out.print("How many numbers will you enter? ");
        int count = scanner.nextInt();
        System.out.println("Enter " + count + " integers:");
        for (int i = 0; i < count; i++) {
            numbers.add(scanner.nextInt());
        }

        System.out.print("Smallest to largest: ");
        while (!numbers.isEmpty()) {
            System.out.print(numbers.remove());
            if (!numbers.isEmpty()) {
                System.out.print(" ");
            }
        }
        System.out.println();
        scanner.close();
    }
}
