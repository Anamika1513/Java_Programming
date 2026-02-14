import java.util.*;

interface Add{
    int Addition(int a , int b);   //automatic abs after declaration in interface class
}

public class lemdaExpression {
    public static void main(String [] args){
        Add sum = (a,b) -> a+b ;      // Abstract variable -> Expression
        Add multi = (a,b) -> a*b ;    
        int res = sum.addition(10,20);
        int res1 = multi.addition(10,20);
        System.out.println("Sum : "+res);
        System.out.println("multiply : "+res1);

    }
    
}
