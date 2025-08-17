package assignmentProjects;

import java.util.Scanner;

public class Difference {
	public static void main(String[] args) {
		System.out.println("Enter the first number");
		Scanner sc= new Scanner(System.in);
		int num1=sc.nextInt();
		
		System.out.println("Enter the second number");
		int num2 =sc.nextInt();
		
		int diff=num1-num2;
		System.out.println( "The difference is : "+diff);
	}
}
