package Hello.Bank;

public class Bank {
	double balance;
	
	Bank(double iBal) {
		this.balance=iBal;
	}
	
	public void deposit(double amount) {
		
		
		balance += amount;
		
	}
	public void Withdrawl(double amount) {
		if(amount > balance) {
			throw new ArithmeticException("insufficent Amount");
		}
		
		balance -= amount;
	}
	public double getBalance() {
		
		return balance;
		
	}
	public static void main(String[] args) {
		Bank bank=new Bank(1000);
		System.out.println(bank.getBalance() );
		bank.deposit(1500);
		System.out.println("After deposit: "+bank.getBalance() );
		bank.Withdrawl(200);
		System.out.println("After Withdrawa: "+bank.getBalance() );
	}

}