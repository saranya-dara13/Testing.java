package Hello.Bank;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestPrime {
	
	

	    @Test
	    void testIfPrime() {
	        TestChecker pc = new TestChecker();
	        assertEquals(true, pc.isPrime(7));
	        
	        
	    }

	    @Test
	    void testNotPrimeNumber() {
	        TestChecker pc = new TestChecker();
	        assertEquals(false, pc.isPrime(9));
	    }

	    @Test
	    void testOneIsNotPrime() {
	        TestChecker pc = new TestChecker();
	        assertEquals(false, pc.isPrime(1));
	    }
	}


