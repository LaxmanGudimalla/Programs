package ObjectAndDataHandling;

import java.util.Scanner;

public class CarMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter car brand:");
        String brand = sc.nextLine();

        System.out.println("Enter car model:");
        String model = sc.nextLine();

        System.out.println("Enter car year:");
        int year = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.println("Enter car color:");
        String color = sc.nextLine();

        // Create Car object
        Car car = new Car(brand, model, year, color);

        // Display car details
        car.display();
    }

}
