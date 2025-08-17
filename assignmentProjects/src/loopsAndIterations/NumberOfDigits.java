package loopsAndIterations;

import java.util.Scanner;

public class NumberOfDigits {

	public static void main(String[] args) {

		System.out.println("Enter the Number");
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		
		int c=0;
		while(n!=0) {
			n/=10;
			c++;
		}
		System.out.println("Number of digits are: "+c);
	}

}
