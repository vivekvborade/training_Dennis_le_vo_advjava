/*
 * Find the first non-repeating character in a string using a LinkedHashMap.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Q5FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        Map<Character, Integer> frequencies = new LinkedHashMap<>();
        for (char character : text.toCharArray()) {
            frequencies.put(character, frequencies.getOrDefault(character, 0) + 1);
        }

        Character firstUnique = null;
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            if (entry.getValue() == 1) {
                firstUnique = entry.getKey();
                break;
            }
        }

        if (firstUnique == null) {
            System.out.println("There is no non-repeating character.");
        } else {
            System.out.println("First non-repeating character: " + firstUnique);
        }
        scanner.close();
    }
}
