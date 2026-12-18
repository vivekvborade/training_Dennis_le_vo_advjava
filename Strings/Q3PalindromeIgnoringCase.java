/*
 * Check whether a string is a palindrome, ignoring case.
 */
import java.util.Scanner;

public class Q3PalindromeIgnoringCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();
        String reversed = new StringBuilder(text).reverse().toString();
        boolean isPalindrome = text.equalsIgnoreCase(reversed);

        System.out.println(isPalindrome ? "Palindrome" : "Not a palindrome");
        scanner.close();
    }
}
