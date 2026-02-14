//write a programm to calculate percentage of a given student in cbse board exam . His marks from 5 subjects must be taken as input from the keyboard ,marks are out of 100

import java.util.*;

public class CalculatePercentage{
	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.println("taking marks input from the user ");

		System.out.print("Enter sub1 marks : ");
		int sub1 = sc.nextInt();
		System.out.print("Enter sub2 : ");
		int sub2 = sc.nextInt();
		System.out.print("Enter sub3 : ");
		int sub3 = sc.nextInt();
		System.out.print("Enter sub4 : ");
		int sub4 = sc.nextInt();
		System.out.print("Enter sub5 : ");
		int sub5 = sc.nextInt();

		long totalMarks = (long)(sub1+sub2+sub3+sub4+sub5);
		float percentage = (totalMarks*100.0f)/500;

		System.out.print("the percentage of the student marks is : ");
		System.out.print(percentage);
		


	}
}