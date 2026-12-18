/*
 * Create a sealed interface Vehicle that permits only Car and Bike.
 */
sealed interface Vehicle permits Car, Bike {
    void move();
}

final class Car implements Vehicle {
    @Override
    public void move() {
        System.out.println("The car drives on the road.");
    }
}

final class Bike implements Vehicle {
    @Override
    public void move() {
        System.out.println("The bike rides on the road.");
    }
}

public class Q5SealedVehicle {
    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(), new Bike()};
        for (Vehicle vehicle : vehicles) {
            vehicle.move();
        }
    }
}
