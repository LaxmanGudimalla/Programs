package recursion;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a Word");
		String str=sc.nextLine();
		
		System.out.println(reverse(str));
	}
	public static String reverse(String str) {
		

		if(str.length()<=1) {
			return str;
			
		}
		
		String extra=reverse(str.substring(1));
		char first=str.charAt(0);
		
		return extra+first;
		
	}
	

}
