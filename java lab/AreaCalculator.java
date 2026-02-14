public class AreaCalculator {

    // Area of Circle
    public double area(double radius) {
        return 3.14159 * radius * radius;
    }

    // Area of Rectangle
    public double area(double length, double width) {
        return length * width;
    }

    // Area of Triangle
    public double area(double base, double height, boolean isTriangle) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        AreaCalculator calc = new AreaCalculator();

        // Circle
        double circleArea = calc.area(5.0);
        System.out.println("Area of Circle: " + circleArea);

        // Rectangle
        double rectangleArea = calc.area(4.0, 6.0);
        System.out.println("Area of Rectangle: " + rectangleArea);

        // Triangle
        double triangleArea = calc.area(8.0, 5.0, true);
        System.out.println("Area of Triangle: " + triangleArea);
    }
}
