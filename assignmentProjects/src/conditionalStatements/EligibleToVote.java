package conditionalStatements;

import java.util.Scanner;

public class EligibleToVote {
	public static void main(String[] args) {
		System.out.println("Enter the age below");
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		
		if(age>=18) {
			System.out.println("This person can Vote");
		}else {
			System.out.println("This person cannot Vote");
		}
	}
}
