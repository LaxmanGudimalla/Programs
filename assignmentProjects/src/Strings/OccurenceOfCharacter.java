package Strings;

import java.util.Scanner;

public class OccurenceOfCharacter {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String str = sc.nextLine();

        System.out.println("Enter the character:");
        String input = sc.next();   // read the whole word
        char ch = input.charAt(0);	//takes first character

        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                count++;
            }
        }

        System.out.println(count );
    }
}
