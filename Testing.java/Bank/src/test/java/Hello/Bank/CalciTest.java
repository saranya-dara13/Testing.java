package Hello.Bank;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

public class CalciTest {
	
		MathHelp help = mock(MathHelp.class);
		
		Calci cal = new Calci(help);
		
		@Test
		void CalculateSumTest() {
			//Stubbing
			when(help.add(8, 8)).thenReturn(16);
			//Act
			int result = cal.CalculateSum(8, 8);
			//Assert
			assertEquals(16,result);
		}
	}


