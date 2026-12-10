/*
 * Print the multiplication table of any number up to 10.
 */
import java.util.Scanner;

public class Q3MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        for (int multiplier = 1; multiplier <= 10; multiplier++) {
            System.out.println(number + " x " + multiplier + " = " + (number * multiplier));
        }

        scanner.close();
    }
}
