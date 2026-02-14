// Interface
interface Animal {
    void sound();       // abstract method
    void eat();         // abstract method
}

// Class implementing the interface
class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("The dog barks.");
    }

    @Override
    public void eat() {
        System.out.println("The dog eats food.");
    }
}

// Main class to test
public class InterfaceTest {
    public static void main(String[] args) {

        Animal a = new Dog();   // Interface reference, Dog object

        a.sound();
        a.eat();
    }
}
