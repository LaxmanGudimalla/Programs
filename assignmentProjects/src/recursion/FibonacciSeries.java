package recursion;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the Number");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.print(fibonacci(i)+" ");
		}
		
	}
	public static int fibonacci(int n) {
//		fr=0; second =1;
//		next=first+second;
//		first=second;
//		second =next;
		
		if(n==0) {
			return 0;
		}else if(n==1) {
			return 1;
		}else {
		return fibonacci(n-1)+fibonacci(n-2);
		}	
		
	}

}
