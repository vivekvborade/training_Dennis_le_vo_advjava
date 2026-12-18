/*
 * Print every element of a list using a method reference.
 */
import java.util.List;

public class Q4PrintWithMethodReference {
    public static void main(String[] args) {
        List<String> names = List.of("Asha", "Ravi", "Mina");
        names.forEach(System.out::println);
    }
}
