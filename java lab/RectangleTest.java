class Rectangle {

    // Attributes
    double width;
    double height;

    // Constructor
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Method to calculate area
    double getArea() {
        return width * height;
    }

    // Method to calculate perimeter
    double getPerimeter() {
        return 2 * (width + height);
    }

    // Method to check if it is a square
    boolean isSquare() {
        return width == height;
    }
}

public class RectangleTest {
    public static void main(String[] args) {

        Rectangle r = new Rectangle(10, 10);

        System.out.println("Area: " + r.getArea());
        System.out.println("Perimeter: " + r.getPerimeter());

        if (r.isSquare()) {
            System.out.println("It is a Square.");
        } else {
            System.out.println("It is NOT a Square.");
        }
    }
}
