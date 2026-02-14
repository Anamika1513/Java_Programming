import java.util.*;

public class person {

    String name;
    int age;

    public person() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name:");
        name = sc.nextLine();
        System.out.println("Enter age:");
        age = sc.nextInt();
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }

    public static void main(String[] args) {
        person p1 = new person();
        person p2 = new person("Anamika", 19);
    }
}
