
class Circle {
    double radius;

    // Constructor
    Circle(double radius) {
        this.radius = radius;
    }

    // Instance method to calculate area
    double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Static method to calculate perimeter
    static double calculatePerimeter(double radius) {
        return 2 * Math.PI * radius;
    }
}

public class CircleDemo {
    public static void main(String[] args) {
        Circle c = new Circle(5);

        System.out.println("Radius: " + c.radius);
        System.out.println("Area: " + c.calculateArea());
        System.out.println("Perimeter: " +
                Circle.calculatePerimeter(c.radius));
    }
}
