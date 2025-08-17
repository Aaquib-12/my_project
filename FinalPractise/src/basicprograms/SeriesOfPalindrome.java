package basicprograms;

import java.util.Scanner;

public class SeriesOfPalindrome {

	public static void main(String[] args) {
		
		System.out.println("Enter Range");
		Scanner scan=new Scanner(System.in);
		int lw=scan.nextInt(), up=scan.nextInt();
		
		for(int i=lw;i<=up;i++)
		{
			int num=i;
			int temp=num;
			int rev=0;
			
			
			while(num>0)
			{
			   
				int rem=num%10;
				rev=rev*10+rem;
				num=num/10;
				
				
			}
			if(temp==rev)
				
				System.out.println(i);
		}
		
		
		
		
		
		

	}

}
