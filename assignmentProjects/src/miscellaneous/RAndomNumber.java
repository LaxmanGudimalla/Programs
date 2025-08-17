package miscellaneous;

public class RAndomNumber {
	    public static void main(String[] args) {
	    	
	        // Math.random() returns a value between 0.0 and 1.0
	    	
	        int randomNum = (int)(Math.random() * 100) + 1; // 1 to 100
	        System.out.println("Random number: " + randomNum);
	    }

}
