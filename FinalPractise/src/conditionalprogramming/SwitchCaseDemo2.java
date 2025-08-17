package conditionalprogramming;

import java.util.Scanner;

public class SwitchCaseDemo2 {

	public static void main(String[] args) {

		
		System.out.println("Enter Date");
        Scanner scan=new Scanner(System.in);
		int date=scan.nextInt();
		
		System.out.println("Enter Month");
        Scanner scan1=new Scanner(System.in);
		int month=scan1.nextInt();
		
		
		String mon=null;
		
		if(month==1)
		{
			mon="JAN";
		}
		
		else if(month==2)
		{
			mon="FEB";
		}
		else if(month==3)
		{
			mon="MAR";
		}
		else if(month==4)
		{
			mon="APR";
		}
		else if(month==5)
		{
			mon="MAY";
		}
		else if(month==6)
		{
			mon="JUN";
		}
		else if(month==7)
		{
			mon="JUL";
		}
		else if(month==8)
		{
			mon="AUG";
		}
		else if(month==9)
		{
			mon="SEP";
		}
		else if(month==10)
		{
			mon="OCT";
		}
		else if(month==11)
		{
			mon="NOV";
		}
		else if(month==12)
		{
			mon="DEC";
		}
		else 
		{
			System.out.println("Invalid Month");
            
		}
		
		System.out.println("Enter Year");
		Scanner scan3=new Scanner(System.in);
		int year=scan3.nextInt();
		
		
		System.out.format("%02d-%s-%04d",date,mon,year);
		
	}

}
