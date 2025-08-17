package basicprograms;

import java.util.Scanner;

public class BestOfMarks {

	public static void main(String[] args) {
		
		System.out.println("Enter Main Exam Marks");
		Scanner scan=new Scanner(System.in);
		int mainmarks=scan.nextInt();
		
		System.out.println("Did you attempted Improvement Exmas?");
		Scanner scan1=new Scanner(System.in);
		String answer=scan1.next();
		
		if(answer.equals("yes"))
			
		{
			System.out.println("Enter Improvement Exam Marks");
			Scanner scan2=new Scanner(System.in);
			int impmarks=scan2.nextInt();
			
			if(impmarks>mainmarks)
			{
				System.out.println("Final Marks :"+impmarks);
			}
			else
				System.out.println("Final Marks :"+mainmarks);
		}
		else
			System.out.println("Final Marks :"+mainmarks);

	}

}
