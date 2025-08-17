package MethodOverloading;

public class Employee {

	
	int id=123, salary=45000;
	String name="Aaquib", profile="Developer";
	
	
	
	public void search(int id)
	{
	  if(this.id==id)
	  System.out.println("Name "+name +"\nID "+id +"\nProfile "+profile+ "\nSalary "+salary);
	  
	  else
		  System.out.println("Data Not Found");
	}
	
	public void search(String name)
	{
	  if(this.name.equals(name))
	  System.out.println("Name "+name +"\nID "+id +"\nProfile "+profile+ "\nSalary "+salary);
	  
	  else
		  System.out.println("Data Not Found");
	}
	
	public void search(String name, int id)
	{
	  if(this.name.equals(name) && this.id==id)
	  System.out.println("Name "+name +"\nID "+id +"\nProfile "+profile+ "\nSalary "+salary);
	  
	  else
		  System.out.println("Data Not Found");
	}
	
	public void search(int id, String name )
	{
	  if(this.name.equals(name) && this.id==id)
	  System.out.println("Name "+name +"\nID "+id +"\nProfile "+profile+ "\nSalary "+salary);
	  
	  else
		  System.out.println("Data Not Found");
	}
	
}
