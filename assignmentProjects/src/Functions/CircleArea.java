package Functions;

import java.util.Scanner;

public class CircleArea {
	public static double areaOfCircle(double radius) {
        return 3.14 * radius * radius; // pi =3.14
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius of the circle:");
        double radius = sc.nextDouble();

        
        System.out.println("Area of the circle: " + areaOfCircle(radius));
    }
}
