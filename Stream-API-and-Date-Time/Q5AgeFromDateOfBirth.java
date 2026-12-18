/*
 * Calculate a person’s age in years from their date of birth using Period.
 */
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Q5AgeFromDateOfBirth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter date of birth (yyyy-MM-dd): ");
        LocalDate dateOfBirth = LocalDate.parse(scanner.nextLine());
        LocalDate today = LocalDate.now();

        if (dateOfBirth.isAfter(today)) {
            System.out.println("Date of birth cannot be in the future.");
        } else {
            int age = Period.between(dateOfBirth, today).getYears();
            System.out.println("Age: " + age + " years");
        }
        scanner.close();
    }
}
