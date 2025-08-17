package assignmentProjects;

import java.util.Scanner;

public class Sum {
	public static void main(String[] args) {
		System.out.println("Enter the number 1");
		Scanner sc= new Scanner(System.in);
		int num1=sc.nextInt();
		
		System.out.println("Enter the number 2");
		int num2 =sc.nextInt();
		
		int sum=num1+num2;
		System.out.println( "The sum is : "+sum);
	}
}
