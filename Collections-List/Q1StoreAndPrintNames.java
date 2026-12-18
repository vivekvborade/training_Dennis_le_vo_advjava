/*
 * Store 5 names in an ArrayList and print them.
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Q1StoreAndPrintNames {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        System.out.println("Enter 5 names:");
        for (int i = 0; i < 5; i++) {
            names.add(scanner.nextLine());
        }

        System.out.println("Names: " + names);
        scanner.close();
    }
}
