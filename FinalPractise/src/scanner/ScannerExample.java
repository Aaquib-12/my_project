package scanner;

import java.util.Scanner;

public class ScannerExample {
	
	
	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("Enter Name:");
		String name=scan.nextLine();
		
		System.out.println("Enter Age:");
		int age= scan.nextInt();
		
		System.out.println("Enter Email:");
		String email= scan.next();
		
		System.out.println("Enter Marks:");
		int marks= scan.nextInt();
		
		System.out.println("Enter Percentage:");
		int per=scan.nextInt();
		
		System.out.println("Enter Higher Studies:");
		boolean hs=scan.nextBoolean();
		
		System.out.println("Enter Grade:");
		char grade=scan.next().charAt(0);
		
		System.out.println("Name :"+name +"\nAge :"+age +"\nEmail :"+email +"\nMarks :"+marks + 
		"\nPercentage :"+per +"\nHigher Studies :"+hs +"\nGrade :"+grade);
		
		
		
		
	}
	
	

}
