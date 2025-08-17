package inheritance;

public class Students {

	//MultiLevel
	
	
	int rollno;
	String name;
	
	public void setDetails(int rollno, String name)
	{
	   this.rollno=rollno;
	   this.name=name;
		
	}
	
	
	public void getDetails()
	{
		System.out.println("Roll No :"+rollno);
		System.out.println("Name :"+ name);
	}
	
	
}
