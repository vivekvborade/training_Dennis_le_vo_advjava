/*
 * Create an abstract class Shape with abstract area(), and implement Circle and Square.
 */
import java.util.Scanner;

abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Square extends Shape {
    private final double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}

public class Q1ShapeAreas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter circle radius: ");
        Shape circle = new Circle(scanner.nextDouble());
        System.out.print("Enter square side: ");
        Shape square = new Square(scanner.nextDouble());

        System.out.println("Circle area: " + circle.area());
        System.out.println("Square area: " + square.area());
        scanner.close();
    }
}
