package basicprograms;

import java.util.Scanner;

public class ReverseOfNumber {

	public static void main(String[] args) {
		
     		
	 System.out.println("Enter a Number");	
	 Scanner scan=new Scanner(System.in);	
	 int num=scan.nextInt();
	 int temp=num;
	 int rev=0;
	 while(num>0)
	 {
		 int rem=num%10;
		 rev=rev*10+rem;
		 num=num/10;
		 
	 }
	 System.out.println("Reverse of "+temp+ " is "+rev);
		
	 if(rev==temp)
	 {
		 System.out.println("Number is Palindrome");
	 }
	 else
		 System.out.println("Number is not a Palindrome");
		}

}
