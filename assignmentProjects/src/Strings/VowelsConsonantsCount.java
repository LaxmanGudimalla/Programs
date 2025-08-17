package Strings;

import java.util.Scanner;

public class VowelsConsonantsCount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String");
		String str=sc.nextLine();
		
		int vowelCount=0,consCount=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			switch(ch) {
				case 'a':
				case 'e':
				case 'i':
				case 'o':
				case 'u':
				case 'A':
				case 'E':
				case 'I':
				case 'O':
				case 'U': vowelCount++;
				break;
				default : 
//					if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z'))
						consCount++;
			}
		}
		System.out.println("Vowels : "+vowelCount  +"\n Consonants :"+consCount);
		
	}

}
