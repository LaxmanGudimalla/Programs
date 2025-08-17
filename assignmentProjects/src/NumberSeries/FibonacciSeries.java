package NumberSeries;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		
		int x=0,y=1;
		for(int i=1;i<=num;i++){
			
			System.out.println(x + ",");
			
			int sum=x+y;
			x=y;
			y=sum;
		}
	}

}
