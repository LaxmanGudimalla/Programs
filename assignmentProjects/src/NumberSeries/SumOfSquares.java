package NumberSeries;

import java.util.Scanner;

public class SumOfSquares {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number below");
        int n = sc.nextInt();
        
        int sum = 0;
        for (int i=1; i <= n; i++) {
            sum=sum+i*i;
        }
        
        System.out.println(sum);
        
    }
}
