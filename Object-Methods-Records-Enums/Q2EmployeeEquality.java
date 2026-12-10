/*
 * Override equals and hashCode so two Employee objects with the same id are equal.
 */
import java.util.Objects;
import java.util.Scanner;

class Employee {
    private final int id;
    private final String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Employee employee)) return false;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }
}

public class Q2EmployeeEquality {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first employee id and name: ");
        int firstId = Integer.parseInt(scanner.nextLine());
        String firstName = scanner.nextLine();
        System.out.print("Enter second employee id and name: ");
        int secondId = Integer.parseInt(scanner.nextLine());
        String secondName = scanner.nextLine();

        Employee first = new Employee(firstId, firstName);
        Employee second = new Employee(secondId, secondName);
        System.out.println("Equal: " + first.equals(second));
        System.out.println("Same hash code: " + (first.hashCode() == second.hashCode()));
        scanner.close();
    }
}
