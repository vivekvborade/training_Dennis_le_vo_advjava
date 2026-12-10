/*
 * Read a person's age and print Adult or Minor using the ternary operator.
 */
import java.util.Scanner;

public class Q5AdultOrMinor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        String status = (age >= 18) ? "Adult" : "Minor";

        System.out.println(status);
        scanner.close();
    }
}
