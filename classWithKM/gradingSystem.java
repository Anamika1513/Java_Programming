import java.util.*;
public class gradingSystem{
	public static void main(String[] args){
		int num;
		System.out.println("enter a %age : ");
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		
		switch(num/10){
		case 10:
			System.out.println("Grade A++");
			break;

		case 9:
			System.out.println("Grade A");
			break;

		case 8:
			System.out.println("Grade B++");
			break;

		case 7:
			System.out.println("Grade B");
			break;

		case 6:
			System.out.println("Grade C++");
			break;

		case 5:
			System.out.println("Grade C");
			break;

		default:
			System.out.println("Fail");
		}
	}
	
}