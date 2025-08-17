package conditionalprogramming;

import java.util.Scanner;

public class SwitchCaseDemo1 {

	public static void main(String[] args) {
		
		System.out.println("Enter Date : ");
		Scanner scan=new Scanner(System.in);
		int date=scan.nextInt();

		
		System.out.println("Enter Month : ");
		Scanner scan1=new Scanner(System.in);
		int month=scan1.nextInt();
		
		
		System.out.println("Enter Year : ");
		Scanner scan2=new Scanner(System.in);
		int year=scan2.nextInt();
		
		System.out.printf("%02d-%02d-%04d",date,month,year);
		
	}

}
