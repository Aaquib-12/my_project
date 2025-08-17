package basicprograms;

import java.util.Scanner;

public class MaxMin {
	public static void main(String[] args) {
		
		System.out.println("Enter Array Size");
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		
		int a[]=new int [size];
		
		System.out.println("Enter Array Values");
		for(int i=0;i<a.length;i++)
		{
			a[i]=scan.nextInt();
			
		}
		for(int x:a)
		{
			System.out.println(x);
		}
		
		int max=a[0];
		int min=a[0];
		
		for(int i=0;i<a.length;i++)
		{
			if(max<a[i])
				max=a[i];
			
			if(min>a[i])
				min=a[i];
		}
		System.out.println("Greatest Number "+max);
		System.out.println("Smallest Number "+min);
	}

}
