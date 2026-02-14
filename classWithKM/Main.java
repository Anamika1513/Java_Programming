
class MathUtils {

    // Addition (int)
    public int add(int a, int b) {
        return a + b;
    }

    // Addition (double)
    public double add(double a, double b) {
        return a + b;
    }

    // Multiplication (int)
    public int multiply(int a, int b) {
        return a * b;
    }

    // Multiplication (double)
    public double multiply(double a, double b) {
        return a * b;
    }

    // Subtraction (int)
    public int subtract(int a, int b) {
        return a - b;
    }

    // Subtraction (double)
    public double subtract(double a, double b) {
        return a - b;
    }

    // Division (int)
    public double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero not allowed!");
            return 0;
        }
        return (double) a / b;
    }

    // Division (double)
    public double divide(double a, double b) {
        if (b == 0.0) {
            System.out.println("Error: Division by zero not allowed!");
            return 0.0;
        }
        return a / b;
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        MathUtils math = new MathUtils();

        // Integer operations
        System.out.println("Addition (int): " + math.add(10, 5));
        System.out.println("Subtraction (int): " + math.subtract(10, 5));
        System.out.println("Multiplication (int): " + math.multiply(10, 5));
        System.out.println("Division (int): " + math.divide(10, 5));

        // Double operations
        System.out.println("Addition (double): " + math.add(10.5, 5.3));
        System.out.println("Subtraction (double): " + math.subtract(10.5, 5.3));
        System.out.println("Multiplication (double): " + math.multiply(10.5, 5.3));
        System.out.println("Division (double): " + math.divide(10.5, 5.3));
    }
}

