/*
 * Add two 3 × 3 matrices and print the result.
 */
import java.util.Scanner;

public class Q5AddTwoMatrices {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] first = new int[3][3];
        int[][] second = new int[3][3];
        int[][] sum = new int[3][3];

        System.out.println("Enter the 9 elements of the first matrix:");
        readMatrix(scanner, first);
        System.out.println("Enter the 9 elements of the second matrix:");
        readMatrix(scanner, second);

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                sum[row][column] = first[row][column] + second[row][column];
            }
        }

        System.out.println("Sum matrix:");
        for (int[] row : sum) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void readMatrix(Scanner scanner, int[][] matrix) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                matrix[row][column] = scanner.nextInt();
            }
        }
    }
}
