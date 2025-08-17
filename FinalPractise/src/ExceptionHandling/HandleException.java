package ExceptionHandling;

import java.util.Scanner;

public class HandleException {
	
	
	public static void main(String[] args) {
	
		double accountbalance=15000;
		
		System.out.println("Please Enter Withdrawal Amount");
		
		Scanner scan=new Scanner(System.in);
		double amount=scan.nextDouble();
		
		if(amount<=accountbalance)
		{
			accountbalance-=amount;
			System.out.println("Current Balance "+accountbalance);
			
		}
		else
		{
			try
			{
			throw new InsufficientBalanceException();
			}
			catch(InsufficientBalanceException e)
			{
				System.out.println(e.getMessage());
			}
		}
		
		System.out.println("End of program");
	}
	
	
	
	
      

}
