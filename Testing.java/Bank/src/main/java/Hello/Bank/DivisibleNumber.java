package Hello.Bank;
import java.util.Scanner;

public class DivisibleNumber {
	
	
	static String checkNumber(int num) {
		if(num %5==0 && num%3==0) {
			return "fizzbizz";
		}
		else if(num %5 ==0) {
			return "fizz";
			
		}
		else if(num %3 ==0) {
			return "bizz";
		} else {
		return String.valueOf(num);
		
	}
	
	}

}
