/*
 * Store country → capital in a TreeMap and print it in sorted order.
 */
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Q4CountryCapitalsTreeMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> capitals = new TreeMap<>();

        System.out.print("How many countries will you enter? ");
        int count = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < count; i++) {
            System.out.print("Country: ");
            String country = scanner.nextLine();
            System.out.print("Capital: ");
            String capital = scanner.nextLine();
            capitals.put(country, capital);
        }

        System.out.println("Countries and capitals in sorted order:");
        for (Map.Entry<String, String> entry : capitals.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
        scanner.close();
    }
}
