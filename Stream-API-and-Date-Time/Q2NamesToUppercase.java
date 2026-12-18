/*
 * Convert a list of names to uppercase using map.
 */
import java.util.List;
import java.util.stream.Collectors;

public class Q2NamesToUppercase {
    public static void main(String[] args) {
        List<String> names = List.of("Asha", "Ravi", "Mina");
        List<String> uppercaseNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Uppercase names: " + uppercaseNames);
    }
}
