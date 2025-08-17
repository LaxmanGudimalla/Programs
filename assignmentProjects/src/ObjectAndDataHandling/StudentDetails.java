package ObjectAndDataHandling;

public class StudentDetails {
	 String name;
	    int age;
	    String rollNumber;

	    // Constructor to initialize student details
	    StudentDetails(String name, int age, String rollNumber) {
	        this.name = name;
	        this.age = age;
	        this.rollNumber = rollNumber;
	    }

	    // Method to display student details
	    public void display() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Roll Number: " + rollNumber);
	    }
}
