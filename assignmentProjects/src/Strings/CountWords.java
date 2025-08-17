package Strings;

import java.util.Scanner;

public class CountWords {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        
        String str = sc.nextLine().trim(); // remove start and end spaces

        String[] words = str.split(" ");
        System.out.println("Number of Words: " + words.length);
        
    }
}
