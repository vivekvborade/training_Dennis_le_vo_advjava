/*
 * Create Vehicle → Car and call the parent constructor with super.
 */
import java.util.Scanner;

class Vehicle {
    protected String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    Car(String brand, int numberOfDoors) {
        super(brand);
        this.numberOfDoors = numberOfDoors;
    }

    void printDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Number of doors: " + numberOfDoors);
    }
}

public class Q2VehicleCarSuper {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter car brand: ");
        String brand = scanner.nextLine();
        System.out.print("Enter number of doors: ");
        int numberOfDoors = Integer.parseInt(scanner.nextLine());

        Car car = new Car(brand, numberOfDoors);
        car.printDetails();
        scanner.close();
    }
}
