package Hello.Bank;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class AccountTest {
	
		
		@Nested
		class WithDrawSufficientBalance{
			
			 @Test
		        void withdrawAmountLessThanBalance() {
		            Account account = new Account(1000);

		            account.withdraw(400);

		            assertEquals(600, account.balance);
		        }

		        @Test
		        void withdrawExactBalance() {
		            Account account = new Account(500);

		            account.withdraw(500);

		            assertEquals(0, account.balance);
		        }
		}
		@Nested
		class WithDrawInSufficientBalance{
			//test method
			
	        @Test
	        @DisplayName("SufficentBalance")
	        @Tag("fast")
	        
	        void withdrawMoreThanBalance() {
	            Account account = new Account(300);

	            RuntimeException exception = assertThrows(
	                    RuntimeException.class,
	                    () -> account.withdraw(500)
	            );

	            assertEquals("Insufficient balance", exception.getMessage());
	        }
		}
	}


