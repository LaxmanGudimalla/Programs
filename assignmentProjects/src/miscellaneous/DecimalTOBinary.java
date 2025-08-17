package miscellaneous;

import java.util.Scanner;

public class DecimalTOBinary {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a decimal number:");
        int decimal = sc.nextInt();

        // Convert to binary
        String binary = Integer.toBinaryString(decimal); //method in Integer class

        System.out.println(binary);
    }
}
