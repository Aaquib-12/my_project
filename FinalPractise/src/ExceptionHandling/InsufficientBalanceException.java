package ExceptionHandling;

public class InsufficientBalanceException extends ArithmeticException{

	public InsufficientBalanceException()
	{
		
		super("Balance is Insufficient, Withdrawal can't be done!!!");
		
	}
	
	
}
