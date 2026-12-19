/*
 * Check whether two strings are anagrams.
 */
import java.util.Arrays;
import java.util.Scanner;

public class Q5CheckAnagrams {
    private static String normalize(String text) {
        return text.replaceAll("\\s+", "").toLowerCase();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String first = normalize(scanner.nextLine());
        System.out.print("Enter the second string: ");
        String second = normalize(scanner.nextLine());

        char[] firstCharacters = first.toCharArray();
        char[] secondCharacters = second.toCharArray();
        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);

        boolean areAnagrams = Arrays.equals(firstCharacters, secondCharacters);
        System.out.println(areAnagrams ? "Anagrams" : "Not anagrams");
        scanner.close();
    }
}
