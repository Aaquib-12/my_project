package ExceptionHandling;

import java.util.Scanner;

public class VoterRegistration {
	
	public static void main(String[] args) {
		
		System.out.println("Welcome to Voter Registration");
		System.out.println("Please Enter Your Age");
		
		Scanner scan=new Scanner(System.in);
		int age=scan.nextInt();
		
		if(age>=18)
		{
			System.out.println("Eligible for voting...please proceed with registration");
		}
		
		
		else
		{
			try
			{
				throw new InvalidAgeException();	
			}
			
			catch(InvalidAgeException e)
			{
				System.out.println(e.getMessage());
				
			}
			
		 }
		
		System.out.println("End of program");
		
		
	}
	

}
