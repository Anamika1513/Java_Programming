import java.util.*;

public class Factorial {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    int num, fact = 1;
    System.out.print("Enter the value : ");
    num = sc.nextInt();

    do{
        fact*=num;
        num--;
    }while(num>0);

    System.out.println("Factorial is : "+ fact);
}
}
