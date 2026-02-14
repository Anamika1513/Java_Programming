// Base class
class Shape {

    String color;

    // Method of base class
    void display() {
        System.out.println("This is a shape.");
    }
}

// Derived class
class Circle extends Shape {

    double radius;

    // Constructor
    Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    // Method specific to Circle
    double getArea() {
        return 3.14159 * radius * radius;
    }

    // Overriding method
    @Override
    void display() {
        System.out.println("This is a circle.");
        System.out.println("Color: " + color);
        System.out.println("Radius: " + radius);
    }
}

// Main class to test
public class InheritanceTest {
    public static void main(String[] args) {

        Circle c = new Circle(5.0, "Red");

        c.display();
        System.out.println("Area of Circle: " + c.getArea());
    }
}
