class Person {

    String name;
    int age;

    // Default Constructor
    Person() {
        name = "Unknown";
        age = 0;
    }

    // Parameterized Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("-----------------------");
    }
}

public class Main {
    public static void main(String[] args) {

        // Creating object using default constructor
        Person p1 = new Person();
        
        // Creating object using parameterized constructor
        Person p2 = new Person("Hannah", 20);

        // Printing the details
        p1.display();
        p2.display();
    }
}
