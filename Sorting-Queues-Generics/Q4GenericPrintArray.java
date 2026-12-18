/*
 * Write a generic method that prints any array.
 */
public class Q4GenericPrintArray {
    private static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4};
        String[] names = {"Asha", "Ravi", "Mina"};

        System.out.print("Numbers: ");
        printArray(numbers);
        System.out.print("Names: ");
        printArray(names);
    }
}
