import java.util.*;

public class Input{
	public static void main(String[] args){
		System.out.println("Taking input from the user");
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter num1 : ");
		int num1 = sc.nextInt();
		System.out.print("Enter num2 : ");
		int num2 = sc.nextInt();

		System.out.print("the sum of these num is : ");
		System.out.print(num1+num2);
	}
}