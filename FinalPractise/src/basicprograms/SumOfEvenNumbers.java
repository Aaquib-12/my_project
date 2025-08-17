package basicprograms;

import java.util.Scanner;

public class SumOfEvenNumbers {

	public static void main(String[] args) {
		
		System.out.println("Enter Range");
		Scanner scan=new Scanner(System.in);
		int lw=scan.nextInt(),up=scan.nextInt();
		
		int sum=0;
		
		for(int i=lw;i<=up;i++)
		{
			
			if(i%2==0)
			{
				System.out.println(i);
				sum=sum+i;
			}
			}
				
		System.out.println("Sum is "+sum);
	}

}
