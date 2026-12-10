/*
 * Handle ArrayIndexOutOfBoundsException when accessing an invalid index.
 */
import java.util.Scanner;

public class Q2ArrayIndexException {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Enter an array index (0 to 4): ");
        int index = scanner.nextInt();

        try {
            System.out.println("Value: " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Invalid index. The array has indexes 0 through 4.");
        }

        scanner.close();
    }
}
