package loopsAndIterations;

import java.util.Scanner;

public class ReverseDigits {

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		
		int rev=0;
		while(n!=0) {
			int temp=n%10;
			rev=rev*10+temp;
			n=n/10;
		}
		System.out.println(rev);

	}

}
