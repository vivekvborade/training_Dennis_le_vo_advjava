/*
 * Use a Predicate<Integer> to check if a number is even.
 */
import java.util.Scanner;
import java.util.function.Predicate;

public class Q2EvenPredicate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Predicate<Integer> isEven = number -> number % 2 == 0;

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        System.out.println(number + (isEven.test(number) ? " is even." : " is odd."));
        scanner.close();
    }
}
