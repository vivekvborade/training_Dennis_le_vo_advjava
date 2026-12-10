/*
 * Write an overloaded add method for two ints, three ints and two doubles.
 */
import java.util.Scanner;

class Calculator {
    int add(int first, int second) {
        return first + second;
    }

    int add(int first, int second, int third) {
        return first + second + third;
    }

    double add(double first, double second) {
        return first + second;
    }
}

public class Q3OverloadedAdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.print("Enter two integers: ");
        int first = scanner.nextInt();
        int second = scanner.nextInt();
        System.out.println("Sum: " + calculator.add(first, second));

        System.out.print("Enter three integers: ");
        int third = scanner.nextInt();
        int fourth = scanner.nextInt();
        int fifth = scanner.nextInt();
        System.out.println("Sum: " + calculator.add(third, fourth, fifth));

        System.out.print("Enter two decimal numbers: ");
        double sixth = scanner.nextDouble();
        double seventh = scanner.nextDouble();
        System.out.println("Sum: " + calculator.add(sixth, seventh));

        scanner.close();
    }
}
