import java.util.*;

public class larAndSmalles {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        System.out.print("Enter the value of a : ");
        a = sc.nextInt();
        System.out.print("Enter the value of b : ");
        b = sc.nextInt();
        System.out.print("Enter the value of c : ");
        c = sc.nextInt();

        //Largest number 
        
        if(a>b && a>c){
            System.out.println("a is largest");
        }
        else if(b>a && b>c){
            System.out.println("b is largest");
        }
        else{
            System.out.println("c is largest");
        }

        // Smallest number

        if(a<b && a<c){
            System.out.println("a is smallest");
        }
        else if(b<a && b<c){
            System.out.println("b is smallest");
        }
        else{
            System.out.println("c is smallest");
        }

    }
}
