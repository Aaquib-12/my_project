package ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException, FileNotFoundException {
		
		
		System.out.println("Enter value of x");
		
		Scanner scan=new Scanner(System.in);
		int x=scan.nextInt();
		
		Thread.sleep(3000);
		new FileInputStream("D://XYZ.TXT");
		
		
		
		System.out.println("Enter value of y");
		int y=scan.nextInt();
		
		//int z=x/y;
		
		try
		{
		System.out.println("Quotient is "+x/y);
		System.out.println("Remainder is "+x%y);
		}
		
		catch(ArithmeticException | NullPointerException e)
		{
			System.out.println(e.getMessage());
			System.out.println(" Please Enter Non Zero Values");
		}
		
		catch(RuntimeException re)
		{
			
		}
		
		
		finally
		{
			System.out.println("In Finally Block");
		}
		

		
	}
	
	
}

