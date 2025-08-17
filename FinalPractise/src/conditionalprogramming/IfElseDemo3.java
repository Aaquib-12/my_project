package conditionalprogramming;

import java.util.Scanner;

public class IfElseDemo3 {

	public static void main(String[] args) {

		
		System.out.println("Enter Your Salary");
		Scanner scan=new Scanner(System.in);
		int sal=scan.nextInt();
		
		System.out.println("Enter Your Department(IT or NIT) : ");
		Scanner scan1=new Scanner(System.in);
		String dept=scan1.next();
		
		
		if(sal<=30000)
		{
			if(dept.equals("NIT"))
			{
			sal=sal+(sal*10)/100;
			}
			else
			{
				sal=sal+(sal*15)/100;
			}
		}
		
		else if(sal>30000 && sal<=50000)
		{
			sal=sal+(sal*20)/100;
		}
		
		else
			
		{
			sal=sal+(sal*30)/100;
		
		}
		
		System.out.println("New Salary is "+sal);
		}

}
