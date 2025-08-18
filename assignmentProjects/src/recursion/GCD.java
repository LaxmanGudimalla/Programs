package recursion;

import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the First Number");
		int num1=sc.nextInt();
		System.out.println("Enter the Second Number");
		int num2=sc.nextInt();
		
		System.out.println(gcd(num1,num2));
    }
    
	public static int gcd(int a, int b) {
        if (b == 0) {
            return a;  // base case
        }
        return gcd(b, a % b);  // recursion
    }


}
