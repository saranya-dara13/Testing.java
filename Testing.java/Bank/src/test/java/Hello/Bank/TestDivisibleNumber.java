package Hello.Bank;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestDivisibleNumber {
	
		@Test
		void ShouldReturnFizzBizzTest() {
			assertEquals("fizzbizz", DivisibleNumber.checkNumber(15));
			
		}
		void ShouldReturnFizzTest() {
			assertEquals("fizz", DivisibleNumber.checkNumber(10));
			
		}
		void ShouldReturnBizzTest() {
			assertEquals("bizz", DivisibleNumber.checkNumber(9));
			
		}
		void ShouldReturnAnywordReturnNumber() {
			assertEquals("14", DivisibleNumber.checkNumber(14));
			
		}
		
		

	}
