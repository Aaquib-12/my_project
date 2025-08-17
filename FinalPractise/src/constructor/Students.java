package constructor;

public class Students {
	
	private String name;
	private int id;
	private float per;
	
	
	public Students(String name, int id, float per)
	{
		
		System.out.println("I am in constructor with Parameter");
		this.name=name;
		this.id=id;
		this.per=per;
		
	}
	
	public Students(int id, float per, String name)
	{
		System.out.println("I am in constructor with Parameter");
		this.name=name;
		this.id=id;
		this.per=per;
		
	}
	
	public void display()
	{
		System.out.println("Name:"+name +"\nID :"+id + "\nPercentage :"+per);
		
	}
	
	
	protected Students()
	{
		
		System.out.println("I am in constructor without parameter");
		
		id=123;
		name="Aaron";
		per=99;
	}
	
	public static void main(String[] args) {
		
		Students s1= new Students("aaquib",123,94);
		s1.display();
		
		Students s2= new Students(124,99.9f,"Ahmed");
		s2.display();
		
		Students s3= new Students();
		s3.display();
		
		
		
		
	}

}
