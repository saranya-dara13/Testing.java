package Hello.Bank;

public class Account {
	
	    int balance;

	    public Account(int balance) {
	        this.balance = balance;
	    }

	    public void withdraw(int amount){
	    	if(amount > balance) {
	    		throw new RuntimeException("Insufficient balance");
	    	}
	    	balance -= amount;
	    }
	}


