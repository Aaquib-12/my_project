package encapsulation;

public class Bank {

private double balance=10000.0;

public void GetBalance(int pin)
{
	if(pin==9876)
		System.out.println("Balance is :"+balance);
	
	else
		System.out.println("Invalid Pin");
	
}
	
public void SetBalance(double deposit)
{
	
	balance=balance+deposit;
}
	
	
}
