package miscellaneous;

import java.util.Scanner;

public class AutomorphicNumber {
	public static void main(String[] args) {	//5 -> 5*5=25 ->ends with 5
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetr the Number");
		int n=sc.nextInt();
		
		boolean isAutomorphic=true; //assume
		
		int square=n*n; int clone=n;
		while(n!=0) {
			if(clone%10!=square%10) {
				isAutomorphic=false;
				break;
			}	
			
			clone/=10;
			square/=10;
		}
		
		if(isAutomorphic)
		System.out.println("Not a Automaorphic Number");
		else
			System.out.println("AutoMorphic Number");
	}
}
