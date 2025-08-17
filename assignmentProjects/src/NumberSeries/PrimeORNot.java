package NumberSeries;

import java.util.Scanner;

public class PrimeORNot {

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		
		if(isPrime(n))
			System.out.println("Prime!!");
		else
			System.out.println("Not a Prime!!");
	}
	
	public static boolean isPrime(int n) {
		if(n<=1)
			return false;
		for(int i=2;i<=n/2;i++) {
			if(n%i==0)
				return false;
		}
		return true;
	}
	

}
