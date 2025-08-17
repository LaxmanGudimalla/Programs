package miscellaneous;

import java.util.Scanner;

public class SimpleInterest {
//SI=(P×R×T)/100 	-> for years
//SI=(p*r*d)/(100*365) ->for days
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Amount");
		int x=sc.nextInt();
		
		System.out.println("Enter Interst Rate");
		int y=sc.nextInt();
		
		System.out.println("Enter Tim PEriod(IN YEARS)");
		int z=sc.nextInt();
		
		double si=(x*y*z)/100;
		System.out.println(si);
	}

}
