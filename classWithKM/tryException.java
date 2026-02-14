import java.util.*;
    class tryException{
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try{
            a=a/b;
            System.out.println(a);
        }
        catch(Exception e)
        {
            System.out.println("Exception caught: Division by zero is not allowed."+e);
        }
       
    }
}
