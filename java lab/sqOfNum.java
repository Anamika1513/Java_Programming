import java.util.*;

public class sqOfNum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num , sq ;
        System.out.print("Entre a num : ");
        num = sc.nextInt();

        for(int i=1;i<=num;i++){
            sq=i*i;
            System.out.println("Square of "+ i + " is : " +sq);
        }
    }
}
