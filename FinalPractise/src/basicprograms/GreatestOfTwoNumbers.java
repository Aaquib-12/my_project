package basicprograms;

import java.util.Scanner;

public class GreatestOfTwoNumbers {

	public static void main(String[] args) {
		
		
		System.out.println("Enter a,b Values");
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt(), b=scan.nextInt();
		
		if(a>b)
		{
			System.out.println("A is Greater");
		}
		
		else if(b>a)
		{
			System.out.println("B is Greater");
		}
		else
			System.out.println("Both are equal");
	}

}
