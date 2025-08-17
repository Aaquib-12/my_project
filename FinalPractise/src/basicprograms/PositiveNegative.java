package basicprograms;

import java.util.Scanner;

public class PositiveNegative {

	public static void main(String[] args) {
		
		
		System.out.println("Enter a Number");
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		
		if(num>0)
		{
			System.out.println("Number is positive");
		}
		else if(num<0)
		{
			System.out.println("Number is Negative");
		}
		
		else
			System.out.println("Number is Zero");
		
	}

}
