package Hello.Bank;

public interface lambda  {
	public void display() {
		
	}
class Atm implements lambda1{
	@Override
	public void display() {
		System.out.println("Atm Working");
		
	}
}
public static  void main(String [] args) {
	Atm a1 = new Atm();
	a1.display();
	
	lambda1 l1=() -> System.out.println("this is form interface");
		}
		

}

