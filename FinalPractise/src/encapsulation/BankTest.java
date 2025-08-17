package encapsulation;

public class BankTest {

	public static void main(String[] args) {

		Bank obj= new Bank();
		obj.GetBalance(9876);
		obj.SetBalance(3000.0);
		obj.GetBalance(9876);
		
	}

}
