/*
 * Create an immutable Point class with x and y.
 */
import java.util.Scanner;

final class Point {
    private final int x;
    private final int y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    int getX() {
        return x;
    }

    int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Point(" + x + ", " + y + ")";
    }
}

public class Q3ImmutablePoint {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x and y coordinates: ");
        Point point = new Point(scanner.nextInt(), scanner.nextInt());
        System.out.println(point);
        System.out.println("x = " + point.getX() + ", y = " + point.getY());
        scanner.close();
    }
}
