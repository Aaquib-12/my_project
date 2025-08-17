package encapsulation;

public class Bank1 {
	
	private float accountbalance=90000;
	private int bankid=1234;
	
	public void GetBalance(int bankid)
	{
		if(this.bankid==bankid)
		System.out.println("Account Balance is :"+accountbalance);
		
		else
			System.out.println("Invalid Bank ID");
	}
	
	public void SetBalance(int bankid, float amount)
	{
		
		if(this.bankid==bankid)
		accountbalance+=amount;
		
		else
			System.out.println("Invalid Bank ID");
		
	}
	

}
