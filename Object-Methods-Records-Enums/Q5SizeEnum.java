/*
 * Create an enum Size (SMALL, MEDIUM, LARGE) with a price for each.
 */
import java.util.Scanner;

enum Size {
    SMALL(5.00),
    MEDIUM(7.50),
    LARGE(10.00);

    private final double price;

    Size(double price) {
        this.price = price;
    }

    double getPrice() {
        return price;
    }
}

public class Q5SizeEnum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter size (SMALL, MEDIUM, LARGE): ");
        String input = scanner.nextLine().trim().toUpperCase();
        try {
            Size size = Size.valueOf(input);
            System.out.println(size + " price: " + size.getPrice());
        } catch (IllegalArgumentException exception) {
            System.out.println("Unknown size: " + input);
        }

        scanner.close();
    }
}
