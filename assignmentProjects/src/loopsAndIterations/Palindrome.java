package loopsAndIterations;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner sc=new Scanner (System.in);
		int num=sc.nextInt();
		
		int rev=0;int temp=num;
		while(num!=0) {
			int dig=num%10;
			rev=rev*10+dig;
			num=num/10;
		}
		if(temp==rev) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}

	}

}
