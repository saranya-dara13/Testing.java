package Hello.Bank;

public class AddClass {
	

	    public int add(int a, int b) {
	        if (a < 0 || b < 0) {
	            throw new IllegalArgumentException("Negative numbers not allowed");
	        } else {
	            return a + b;
	        }
	    }
	}


