package Strings;

import java.util.Scanner;

public class LengthOfString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String below");
		String str=sc.nextLine();
		
		int length=0;
		char[] chars=str.toCharArray();
		for(int i=0;i<chars.length;i++) {
			length++;
		}
		
		
		System.out.println("Length of the String : "+length);
	}

}
