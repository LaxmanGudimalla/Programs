package assignmentProjects;

import java.util.Scanner;

public class CelsiusToFarenheit {
	public static void main(String[] args) {
		System.out.println("Enter celsius");
		Scanner sc= new Scanner(System.in);
		double celsius=sc.nextDouble();
		
		double farenheit= (celsius*9/5)+32;
		
		System.out.println("Celsius to Farenheit : "+farenheit);

		
	}
}
