/*
 * Handle NumberFormatException when parsing “abc” to an int.
 */
public class Q3NumberFormatException {
    public static void main(String[] args) {
        String text = "abc";

        try {
            int number = Integer.parseInt(text);
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException exception) {
            System.out.println("Cannot parse \"" + text + "\" as an integer.");
        }
    }
}
