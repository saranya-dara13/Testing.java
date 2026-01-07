package Hello.Bank;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankTest {
	Bank bank;
	@BeforeEach
	void before() {
		bank = new Bank(1000);
	}

   
    @Test
    public void testInitialBalance() {
        Bank bank = new Bank(1000);
        assertEquals(1000, bank.getBalance());
    }

   
    @Test
    public void testDeposit() {
        Bank bank = new Bank(1000);
        bank.deposit(500);
        assertEquals(1200, bank.getBalance());
    }

 
    @Test
    public void testDepositZero() {
        Bank bank = new Bank(1000);
        bank.deposit(0);
        assertEquals(1000, bank.getBalance());
    }

    
    @Test
    public void testWithdraw() {
        Bank bank = new Bank(1000);
        bank.Withdrawl(200);
        assertEquals(800, bank.getBalance());
    }

    
    @Test
    public void testWithdrawFullAmount() {
        Bank bank = new Bank(1000);
        bank.Withdrawl(1000);
        assertEquals(0, bank.getBalance());
    }
    
    @Test
    public void testWithdrawInsufficientBalance() {
    	Bank bank = new Bank(200);
    	
    	Exception exception = assertThrows(
    			IllegalArgumentException.class,
    			()-> bank.Withdrawl(1000)
    			);

        assertEquals("insufficent Amount", exception.getMessage());
    }
    
    @AfterEach
    public void afterEach() {
    	System.out.println("Tests are Executed");
    }
   
}