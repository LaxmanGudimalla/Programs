package Arrays;

import java.util.Scanner;

public class DisplayUserInput {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		
		//input
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		
		//display
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
