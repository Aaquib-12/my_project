package basicprograms;

import java.util.Scanner;

public class ReverseOfArray {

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
		
		System.out.println("Array Values before Reverse");
		for(int x:a)
		{
			System.out.println(x+" ");
		}
		
		int j=a.length-1;
		
		for(int i=0;i<a.length/2;i++,j--)
		{
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			
			
		}
		System.out.println("Array Values After Reverse");
		for(int x:a)
		{
			System.out.println(x+" ");
		}
	}
	
	
	
}
