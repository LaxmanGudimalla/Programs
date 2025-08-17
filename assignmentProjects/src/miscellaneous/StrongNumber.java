package miscellaneous;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {  //1!+4!+5+ = 1+24+120 =145
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetr the Number");
		int n=sc.nextInt();
		
		int sum=0;int clone=n;
		while(n!=0) {
			int x=n%10;
			
			int fact=1;
			for(int i=1;i<=x;i++) {
				fact=fact*i;
			}
			sum=sum+fact;
			
			n/=10;
		}
		
		if(sum==clone)
			System.out.println("Strong Number");
		else
			System.out.println("Not a Strong Number");
	}

}
