package conditionalprogramming;

import java.util.Scanner;

public class IfElseDemo2 {

	public static void main(String[] args) {

	System.out.println("Enter Your Salary");
	
	  Scanner scan=new Scanner(System.in);
      int sal=scan.nextInt();
	  
      if(sal<=30000)
      {
    	  sal=sal+(sal*10)/100;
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
