package basicprograms;

import java.util.Scanner;

public class Calculator_Switch {

	public static void main(String[] args) {
		
		System.out.println("Enter a,b Values");
		Scanner scan=new Scanner(System.in); 
		int a=scan.nextInt(), b=scan.nextInt();
		
		System.out.println("Select Operator");
		Scanner scan1=new Scanner(System.in);
		char operator=scan1.next().charAt(0);
		
		switch(operator)
		
		{
	/*	
		case '+': System.out.println("Sum is "+(a+b));
		break;
		case '-': System.out.println("Difference is "+(a-b));
		break;
		case '/': System.out.println("Quotient is "+(a/b));
		break;
		case '*': System.out.println("Remaninder is "+(a+b));
		break;
		default : System.out.println("Invalid Operator");
		break;
		*/
		
		
		
		case '*':System.out.println("Mul = "+(a*b));
		break;
		default: System.out.println("invalid operator");
		break;
		case '+': System.out.println("Sum = "+(a+b));
		break;
		case '-':System.out.println("Sub = "+(a-b));
		
		
		
		}

	}

}
