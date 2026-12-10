/*
 * Create an outer class Car with an inner class Engine.
 */
class Car {
    private final String model;

    Car(String model) {
        this.model = model;
    }

    class Engine {
        void start() {
            System.out.println("The engine of the " + model + " is starting.");
        }
    }
}

public class Q2CarInnerEngine {
    public static void main(String[] args) {
        Car car = new Car("Sedan");
        Car.Engine engine = car.new Engine();
        engine.start();
    }
}
