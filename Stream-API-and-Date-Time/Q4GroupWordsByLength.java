/*
 * Group a list of words by their length using groupingBy.
 */
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Q4GroupWordsByLength {
    public static void main(String[] args) {
        List<String> words = List.of("cat", "dog", "apple", "pear", "kiwi", "sun");
        Map<Integer, List<String>> wordsByLength = words.stream()
                .collect(Collectors.groupingBy(String::length));

        wordsByLength.forEach((length, matchingWords) ->
                System.out.println(length + " characters: " + matchingWords));
    }
}
