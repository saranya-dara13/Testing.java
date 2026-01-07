package Hello.Bank;

public class BankAcTransfer {
	
	String name;
	int balance;
	
	BankAcTransfer(String name,int balance){
		this.balance=balance;
		this.name=name;
	}
   void transfer(BankAcTransfer reciver,int amount) {
	   this.balance -= amount;
	   reciver.balance +=amount;
	   
   }
}
