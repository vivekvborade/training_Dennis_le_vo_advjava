/*
 * Sort a list of strings by length using a lambda.
 */
import java.util.ArrayList;
import java.util.List;

public class Q3SortStringsByLength {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("pear", "fig", "watermelon", "plum"));
        words.sort((first, second) -> Integer.compare(first.length(), second.length()));
        System.out.println("Sorted by length: " + words);
    }
}
