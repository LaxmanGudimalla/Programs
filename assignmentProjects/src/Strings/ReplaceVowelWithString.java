package Strings;

import java.util.Scanner;

public class ReplaceVowelWithString {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String result = str.replaceAll("[AEIOUaeiou]", "*");  //uses regex pattern regular expression
        System.out.println(result);
    }
}
