package conditionalStatements;

import java.util.Scanner;

public class DivisibleBy5and11 {

	public static void main(String[] args) {
		System.out.println("Enter a Number Below");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
		if(a%5==0 && a%11==0) {
			 System.out.println("Divisible by 5 & 11");
		}
	}

}
