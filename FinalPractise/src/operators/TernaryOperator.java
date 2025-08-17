package operators;

import java.util.Scanner;

public class TernaryOperator {
	
	public static void main(String[] args) {
		
		System.out.println("Enter value of x");
		Scanner scan= new Scanner(System.in);

		int x=scan.nextInt();  
		  
		System.out.println((x>0 && x<10)? "in range":"out of range");
		
		  
	}

}
