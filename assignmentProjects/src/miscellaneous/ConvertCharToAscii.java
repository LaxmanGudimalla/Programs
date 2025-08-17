package miscellaneous;

import java.util.Scanner;

public class ConvertCharToAscii {

	public static void main(String[] args) {
//		char ch='X';
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Character");
		char ch=sc.next().charAt(0);
		
		int ascii=(int) ch;
		System.out.println(ch +" ASCII is "+ascii);
		
	}

}
