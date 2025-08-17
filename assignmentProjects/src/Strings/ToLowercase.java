package Strings;

import java.util.Scanner;

public class ToLowercase {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String str = sc.nextLine();

        String lowerStr = str.toLowerCase(); 
        System.out.println("Lowercase: " + lowerStr);
    }
}
