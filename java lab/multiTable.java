import java.util.*;

public class multiTable {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num , table;
        System.out.print("Enter a no : ");
        num = sc.nextInt();

        for(int i= 1; i<=num;i++){
            for(int j =1;j<=10;j++){
                table=i*j;
                System.out.println(table);
            }
            System.out.println();
        }
    }
}
