package basicprograms;

import java.util.Scanner;

public class CalculatorElseIf {

	public static void main(String[] args) {
		
		
		System.out.println("Enter a,b Values");
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt(), b=scan.nextInt();
		
		System.out.println("Select Operator");
		Scanner scan1=new Scanner(System.in);
		char operator=scan1.next().charAt(0);
		
		if(operator=='+')
		{
			System.out.println("Sum is "+(a+b));
		}
		
		else if(operator=='-')
		{
			System.out.println("Difference is "+(a-b));
		}

		else if(operator=='/')
		{
			System.out.println("Quotient is "+(a/b));
		}
		
		else if(operator=='*')
		{
			System.out.println("Remainder is "+(a*b));
		}
		
		else
			System.out.println("Invalid Operator");
		
	}

}
