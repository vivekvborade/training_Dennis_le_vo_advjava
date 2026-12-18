/*
 * Sort a list of strings alphabetically and in reverse.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Q3SortStrings {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> words = new ArrayList<>();

        System.out.print("How many strings will you enter? ");
        int count = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter " + count + " strings:");
        for (int i = 0; i < count; i++) {
            words.add(scanner.nextLine());
        }

        List<String> alphabetical = new ArrayList<>(words);
        Collections.sort(alphabetical);
        List<String> reverse = new ArrayList<>(alphabetical);
        Collections.reverse(reverse);

        System.out.println("Alphabetical: " + alphabetical);
        System.out.println("Reverse: " + reverse);
        scanner.close();
    }
}
