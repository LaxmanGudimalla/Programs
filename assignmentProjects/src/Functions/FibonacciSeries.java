package Functions;

import java.util.Scanner;

public class FibonacciSeries {
	 public static void fibonacci(int n) {
	        int a = 0, b = 1;
	        System.out.print("Fibonacci series: ");
	        for (int i = 1; i <= n; i++) {
	            System.out.print(a + " ");
	            int next = a + b;
	            a = b;
	            b = next;
	        }
	        System.out.println();
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter number");
	        int n = sc.nextInt();

	        fibonacci(n);
	    }
}
