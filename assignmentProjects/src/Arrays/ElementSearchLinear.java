package Arrays;

import java.util.Scanner;

public class ElementSearchLinear {

	public static void main(String[] args) {
		int arr[] = {1,8,2,6,7,0,4,9,3,5};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the element to Search");
		int n=sc.nextInt();
		
		int key=0; //temporary key
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==n) {
				key=i;
				break;
			}
		}
		System.out.println("Element is at "+key+" position.");
	}

}
