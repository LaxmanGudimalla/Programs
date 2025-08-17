package recursion;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the Number");
		int n=sc.nextInt();
		
		if(n<1) 
			System.out.println("Factorial is not defined for '0'");
		else
			System.out.println(factorial(n));

	}
	
	public static int factorial(int n) {

		if(n==0||n==1) {
			return 1;
		}
		return n*factorial(n-1);
		
	}

}
