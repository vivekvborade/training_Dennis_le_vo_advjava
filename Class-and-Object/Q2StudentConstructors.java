/*
 * Create a Student class with two constructors and a method that prints details.
 */
import java.util.Scanner;

class Student {
    private String name;
    private int age;

    Student(String name) {
        this(name, 0);
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + (age == 0 ? "Not provided" : age));
    }
}

public class Q2StudentConstructors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student age (or 0 to use the one-argument constructor): ");
        int age = Integer.parseInt(scanner.nextLine());

        Student student = (age == 0) ? new Student(name) : new Student(name, age);
        student.printDetails();

        scanner.close();
    }
}
