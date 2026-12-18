/*
 * Count the frequency of each character in a string using a HashMap.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q3CharacterFrequencyHashMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        Map<Character, Integer> frequencies = new HashMap<>();
        for (char character : text.toCharArray()) {
            frequencies.put(character, frequencies.getOrDefault(character, 0) + 1);
        }

        System.out.println("Character frequencies: " + frequencies);
        scanner.close();
    }
}
