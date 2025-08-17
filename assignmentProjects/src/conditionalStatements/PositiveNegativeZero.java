package conditionalStatements;

import java.util.Scanner;

public class PositiveNegativeZero {
	public static void mian(String[] args) {
		System.out.println("Enter a Number Below");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
		if(a>0) {
			System.out.println("Posituve Number");
		}else if(a<0) {
			System.out.println("Negative Number");
		}else if(a==0) {
			System.out.println("Zero");
		}
	}
}
