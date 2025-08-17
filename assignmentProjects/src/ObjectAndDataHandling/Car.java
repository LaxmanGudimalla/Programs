package ObjectAndDataHandling;

public class Car {
	 String brand;
	    String model;
	    int year;
	    String color;

	    // Constructor to initialize car details
	    Car(String brand, String model, int year, String color) {
	        this.brand = brand;
	        this.model = model;
	        this.year = year;
	        this.color = color;
	    }

	    // Method to display car details
	    void display() {
	        System.out.println("Car Brand: " + brand);
	        System.out.println("Car Model: " + model);
	        System.out.println("Year: " + year);
	        System.out.println("Color: " + color);
	    }
}
