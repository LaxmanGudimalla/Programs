package NumberSeries;

public class LCM {

	public static void main(String[] args) {
		int a=3 ,b =7;
		
		int lcm;			//LCM is always bigger than the any of the two numbers
		if(a>b) lcm=a;
			else lcm=b;
		
		while(true) {
			
			if(lcm%a==0 && lcm%b==0) {
				System.out.println(lcm);
				break;
			}
			lcm++;
		}

	}

}
