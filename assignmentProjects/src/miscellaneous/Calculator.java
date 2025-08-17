package miscellaneous;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        double num1 = sc.nextDouble();

        System.out.println("Enter second number:");
        double num2 = sc.nextDouble();

        System.out.println("enter operator");
        char op = sc.next().charAt(0); //charAt(0) -> takes the first character only

        double result;

        switch (op) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                    result = num1 / num2;
                break;

            default:
                System.out.println("Invalid operation!!");
                return;
        }

        System.out.println(result);
    }
}
