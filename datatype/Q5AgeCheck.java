import java.util.Scanner;

public class Q5AgeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        String result = (age >= 18) ? "Adult" : "Minor";
        System.out.println(result);

        scanner.close();
    }
}
