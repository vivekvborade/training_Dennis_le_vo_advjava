/*
 * Write a lambda that adds two numbers using a custom functional interface.
 */
@FunctionalInterface
interface IntegerAdder {
    int add(int first, int second);
}

public class Q1LambdaAdder {
    public static void main(String[] args) {
        IntegerAdder adder = (first, second) -> first + second;
        System.out.println("Sum: " + adder.add(12, 8));
    }
}
