package Strings;

import java.util.Scanner;

public class RemoveSpaces {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the string:");
	        String str = sc.nextLine();

	        String remSpace = str.replace(" ", ""); // remove spaces
	        System.out.println(remSpace);
	    }
}
