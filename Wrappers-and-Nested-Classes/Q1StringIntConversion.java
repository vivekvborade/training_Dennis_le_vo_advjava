/*
 * Convert a string "123" to an int and back to a string.
 */
public class Q1StringIntConversion {
    public static void main(String[] args) {
        String numberText = "123";
        int number = Integer.parseInt(numberText);
        String convertedBack = Integer.toString(number);

        System.out.println("String to int: " + number);
        System.out.println("Int back to string: " + convertedBack);
    }
}
