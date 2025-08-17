package conditionalprogramming;

import java.util.Scanner;

public class WhileLoopDemo3 {

	public static void main(String[] args) {
		
		
		
		while(true)
		{
		
		System.out.println("Enter an Integer");
		Scanner scan=new Scanner(System.in);
		int ch=scan.nextInt();
		
		if(ch!=0 && ch!=100)
		{
			System.out.println("You have Entered Number "+ch);
			
			
				}
		else
		{
			
			System.out.println("You have entered wrong integer...program terminated...");
			break;
		}
		
	}

	}
}
