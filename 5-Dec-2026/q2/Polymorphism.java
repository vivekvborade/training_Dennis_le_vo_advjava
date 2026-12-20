class Shape {
    double height;
    double length;

    Shape(double height, double length) {
        this.height = height;
        this.length = length;
    }

    double calculateArea() {
        return height * length;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super(0, 0);
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    Rectangle(int height, int length) {
        super(height, length);
    }

    @Override
    double calculateArea() {
        return height * length;
    }
}

class Triangle extends Shape {
    Triangle(int height, int length) {
        super(height, length);
    }

    @Override
    double calculateArea() {
        return 0.5 * height * length;
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Shape c = new Circle(5); 
        Shape r = new Rectangle(20, 100);
        Shape t = new Triangle(10, 10);

        System.out.println("Area: " + c.calculateArea());
        System.out.println("Area: " + r.calculateArea());
        System.out.println("Area: " + t.calculateArea());
    }
}