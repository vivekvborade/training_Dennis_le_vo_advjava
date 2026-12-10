/*
 * Create a record Product(String name, double price) and validate price > 0.
 */
import java.util.Scanner;

record Product(String name, double price) {
    Product {
        if (!(price > 0)) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
    }
}

public class Q4ProductRecord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();

        try {
            Product product = new Product(name, price);
            System.out.println(product);
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid product: " + exception.getMessage());
        }

        scanner.close();
    }
}
