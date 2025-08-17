package Arrays;

public class LargeElementInArray {
	public static void main(String[] args) {
		int arr[]= {2,5,6,9,3};
		
		int largest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest)
				largest=arr[i];
		}
		System.out.println(largest);
	}
}
