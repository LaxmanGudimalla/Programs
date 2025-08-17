package assignmentProjects;

public class SwapWithoutTemporary {
	public static void main(String[] args) {
		int a=20;
		int b=40;
		
		int c=a+b;
		b=c-b;
		a=c-a;
		
		System.out.println("a : "+a +" & "+"b : " +b);
	}
}
