package conditionalStatements;

import java.util.*;
public class GradeFromMarks {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);;
		System.out.println("Enter the Marks");
		int marks=sc.nextInt();
		
//		if(marks>=90&&marks<=100) {
//			System.out.println("A Grade");
//		}else if(marks>=80&&marks<=89) {
//			System.out.println("B Grade");
//		}else if(marks>=70&&marks<=79) {
//			System.out.println("C Grade");
//		}else if(marks>=60&&marks<=69) {
//			System.out.println("D Grade");
//		}else if(marks<60) {
//			System.out.println("E Grade");
//		}
		
		// Using Switch Case!
		
		switch(marks/10) {
			case 10:
			case 9:
				System.out.println("Grade A");
				break;
			case 8:
				System.out.println("Grade B");
				break;
			case 7:
				System.out.println("Grade C");
				break;
			case 6:
				System.out.println("Grade D");
				break;
			default:
				System.out.println("Grade E");
		}

	}

}
