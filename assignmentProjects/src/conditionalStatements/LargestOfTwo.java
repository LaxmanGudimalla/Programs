package conditionalStatements;

import java.util.Scanner;

public class LargestOfTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first Number Below");
		int a=sc.nextInt();
		System.out.println("Enter second number below");
		int b=sc.nextInt();
		
		if(a>b) {
			System.out.println(a+" is the largest number");
		}else {
			System.out.println(b+" is the largest number");
		}
	}

}
