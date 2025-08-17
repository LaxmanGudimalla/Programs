package Arrays;

import java.util.Scanner;

public class SmallestElement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the Array");
		int size= sc.nextInt();
		int[] arr=new int[size];
		//input
		for(int i=0;i<arr.length;i++) {
			System.out.println("Enter the value");
			arr[i]=sc.nextInt();
		}
		
		int smallest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<smallest)
				smallest=arr[i];
		}
		
		System.out.println(smallest);
	}

}
