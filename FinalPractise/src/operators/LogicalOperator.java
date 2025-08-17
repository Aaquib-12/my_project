package operators;

import java.util.Scanner;

public class LogicalOperator {

	public static void main(String[] args) {
		
		System.out.println("Enter Value of x");
		Scanner scan =new Scanner(System.in);
		
		int x=scan.nextInt();
		
		if(x>0 && x<10 || x>=0 && x<=10)
		{
			System.out.println("x is in range");
		}
		else
			System.out.println("x is out of range");
		
	}
	
}
