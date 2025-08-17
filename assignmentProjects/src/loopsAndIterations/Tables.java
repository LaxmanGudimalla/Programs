package loopsAndIterations;

import java.util.Scanner;

public class Tables {

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		
		int x;
		for(int i=1;i<=10;i++) {
			x=i*n;
			System.out.println(n +" * "+ i + " = "+ x);
		}

	}

}
