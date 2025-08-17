package miscellaneous;

import java.util.Scanner;

public class MenuDrivenProgram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		while(true) {
			System.out.println("---------MENU---------");
			System.out.println("1.Addition");
			System.out.println("2.Substraction");
			System.out.println("3.Multiplication");
			System.out.println("4.Division");
			System.out.println("5.Exit");
			System.out.println("Select an Option!!");
			int opt=sc.nextInt();
			
			if(opt==5) {
				System.out.println("Program Exited :)");
			break;
			}
			
			if(opt>5) {
				System.out.println("Please choose the correct option");
				break;
			}
			
			if(opt>=1&&opt<=4) {
				System.out.println("Enter the First Number");
				int num1=sc.nextInt();
				System.out.println("Enter the second Number");
				int num2=sc.nextInt();
				
				switch(opt) {
					case 1:
						System.out.println(num1+num2);
						break;
					case 2:
						System.out.println(num1-num2);
						break;
					case 3:
						System.out.println(num1*num2);
						break;
					case 4:
						System.out.println(num1/num2);
						break;
				}
				
				break;
			}
		}
		

		
	}

}
