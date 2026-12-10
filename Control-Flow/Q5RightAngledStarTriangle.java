/*
 * Print a right-angled triangle of * with n rows.
 */
import java.util.Scanner;

public class Q5RightAngledStarTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();

        for (int row = 1; row <= rows; row++) {
            for (int column = 1; column <= row; column++) {
                System.out.print("*");
            }
            System.out.println();
        }

        scanner.close();
    }
}
