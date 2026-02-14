import java.util.*;
public class bitOps{
	public static void main(String[] a2){
	int a,b;
	Scanner sc = new Scanner(System.in);
	a = sc.nextInt();
	b = sc.nextInt();
	System.out.println("Bitwise AND : "+(a&b));
	System.out.println("Bitwise Or : "+(a|b));
	System.out.println("Bitwise XOR : "+(a^b));
	}
}