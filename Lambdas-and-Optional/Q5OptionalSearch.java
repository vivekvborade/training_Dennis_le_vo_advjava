/*
 * Return an Optional<String> from a search method and print "Not found" when empty.
 */
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Q5OptionalSearch {
    private static Optional<String> findName(List<String> names, String target) {
        return names.stream()
                .filter(name -> name.equalsIgnoreCase(target))
                .findFirst();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> names = List.of("Asha", "Ravi", "Mina");

        System.out.print("Enter a name to search for: ");
        String target = scanner.nextLine();
        String result = findName(names, target).orElse("Not found");
        System.out.println(result);
        scanner.close();
    }
}
