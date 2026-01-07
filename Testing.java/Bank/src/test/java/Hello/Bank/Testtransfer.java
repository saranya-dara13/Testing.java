package Hello.Bank;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class Testtransfer {
	
	@Test
	void TestTransferingAmount() {
		BankAcTransfer sender = new BankAcTransfer("Jackson",1000);
		BankAcTransfer reciver = new BankAcTransfer("Biebar",2000);
		
		sender.transfer(reciver,200);
		assertEquals(800, sender.balance);
		assertEquals(2200, reciver.balance);
		
	}

}

