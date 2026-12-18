/*
 * From a list of numbers, print only the even numbers using a stream.
 */
import java.util.List;

public class Q1FilterEvenNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(4, 7, 10, 13, 16, 21);
        System.out.println("Even numbers:");
        numbers.stream()
                .filter(number -> number % 2 == 0)
                .forEach(System.out::println);
    }
}
