/*
 * Create a generic class Pair<K, V> and use it with two different types.
 */
class Pair<K, V> {
    private final K key;
    private final V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Pair{" + key + ", " + value + "}";
    }
}

public class Q5GenericPair {
    public static void main(String[] args) {
        Pair<String, Integer> studentScore = new Pair<>("Asha", 95);
        Pair<Integer, Boolean> itemAvailability = new Pair<>(101, true);

        System.out.println(studentScore);
        System.out.println(itemAvailability);
    }
}
