package Functions;

import java.util.Scanner;

public class Add2Nums {
	public static int addNumbers(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        int sum = addNumbers(num1, num2); // Call the function
        System.out.println("Sum: " + sum);
    }
}
