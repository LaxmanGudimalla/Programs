package NumberSeries;

import java.util.Scanner;

public class ArmstrongInRange {
	public static void main(String[] args) {   //1'3+5'3+3'3 = 153
		System.out.println("Enter the Number");
		Scanner sc=new Scanner(System.in);
		int num= sc.nextInt();
		
		for(int i=10;i<=num;i++) { //before 10 everything is armstrong
			if(isArmstrong(i))
				System.out.println(i);
		}
	}
	
	public static boolean isArmstrong(int n) {
		int clone=n,compare=n; 
		int count=0; 
		while(n>0){
			count++;
			n/=10;
		}
		
		int res=0;
		while(clone!=0) {
			int digit=clone%10;
			int power=1;
			
			for(int i=1;i<=count;i++) {
				power=power*digit;
			}
			res=res+power;
			clone=clone/10;
		}
		
		if(res==compare)
			return true;
		else 
			return false;
	}
}
