import java.util.*;

public class swapVar {
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        
        System.out.println("original value of a : "+ a);
        System.out.println("Original value of b : "+ b);

        a = a+b;
        b = a-b;
        a = a-b;

       System.out.println("after Swaping , value of a : "+ a);
       System.out.println("after Swaping , value of b : "+ b); 

    }
    
}
