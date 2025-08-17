package miscellaneous;

import java.util.Scanner;

public class HarshadNumber {		//153/1+5+3

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enetr the Number");
		int n=sc.nextInt();
		
		int sum=0;int clone=n;
		while(n!=0) {
			int x=n%10;
			sum=sum+x;
			n/=10;
		}
		System.out.println(sum);

		if(clone%sum==0){
			System.out.println("Harshads Number");
		}else {
			System.out.println("Not a Harshads Number");
		}
	}

}
