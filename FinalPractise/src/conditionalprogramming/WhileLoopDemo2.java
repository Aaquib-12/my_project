package conditionalprogramming;

import java.util.Scanner;

public class WhileLoopDemo2 {

	public static void main(String[] args) {
	
		while(true)
			{
			
		System.out.println("Enter Some Character");	
		Scanner scan=new Scanner(System.in);	
		char ch=scan.next().charAt(0);
		
		if(ch=='x' || ch=='X')
		{
			System.out.println("x Entered program terminating...");
			break;
		}
		else
			
		{
			System.out.println("You have entered character "+ch);
		}
		  
			
		}

	}

}
