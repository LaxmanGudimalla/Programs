package ObjectAndDataHandling;

import java.util.Scanner;

public class StudentMain {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student name:");
        String name = sc.nextLine();

        System.out.println("Enter student age:");
        int age = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.println("Enter student roll number:");
        String rollNumber = sc.nextLine();

        // Create a Student object
        StudentDetails student = new StudentDetails(name, age, rollNumber);

        // Display student details
        student.display();
    }
}
