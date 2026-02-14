import java .util.*;
public class positiveNegative{
	public static void main(String[] args){
		int a;
		Scanner sc = new Scanner(System.in);
		a = sc.nextInt();
		// b = sc.nextInt();
		if (a<0){
			System.out.println("value is negative");
		}
		else if (a>0){
			System.out.println("value is positive");
		}
		else{
			System.out.println("value is equal to 0");
		}
	}
}
