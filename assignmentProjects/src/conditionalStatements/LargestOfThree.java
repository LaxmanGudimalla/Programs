package conditionalStatements;

import java.util.Scanner;

public class LargestOfThree {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first Number Below");
		int a=sc.nextInt();
		System.out.println("Enter second number below");
		int b=sc.nextInt();
		System.out.println("Enter third number below");
		int c=sc.nextInt();
		
//		int d= Math.abs(c);
		
		if(a>b&&a>c) {
			System.out.println(a+" is the largest number");
		}else if(b>c&&b>a){
			System.out.println(b+" is the largest number");
		}else if(c>a&&c>b) {
			System.out.println(c+" is the largest number");
		}
	}
}
