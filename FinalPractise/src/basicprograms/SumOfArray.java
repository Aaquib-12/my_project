package basicprograms;

import java.util.Scanner;

public class SumOfArray {

	public static void main(String[] args) {
	
		
		System.out.println("Enter Array Size");
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		
		int a[]=new int[size];
		System.out.println("Enter Array Values");
		for(int i=0;i<a.length;i++)
		{
			a[i]=scan.nextInt();
		}
		
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
		
		System.out.println("Sum is "+sum);
		
	}
	
}
