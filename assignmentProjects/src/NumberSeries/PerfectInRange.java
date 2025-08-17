package NumberSeries;

import java.util.Scanner;

public class PerfectInRange {

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		Scanner sc=new Scanner(System.in);
		int num= sc.nextInt();
		
		for(int i=1;i<=num;i++) {      // 6 ->1,2,3(Divisors) ->1+2+3=6
			if(isPerfect(i))
				System.out.println(i);
		}
	}
	
	public static boolean isPerfect(int n) {
		
		
		int sum=0;int temp=n;
		for(int i=1;i<=temp-1;i++) {
			if(temp%i==0) {
				sum=sum+i;
			}
			
		}
		return sum==n;
	}
}
