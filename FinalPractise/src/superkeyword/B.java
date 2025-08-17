package superkeyword;

public class B extends A {

	int x;
	int y=80;
	
	public void putX(int x)
	{
		
		this.x=x;
	}
	
	public void greet(String name)
	 {
		 
		 System.out.println("Hi...."+name+"..Wazzup?...");
	 }
	
	
	public void showAll()
	{
		System.out.println("Value of x is "+x);
		System.out.println("Value of x is "+super.x);
		System.out.println("Value of x is "+this.x);
		System.out.println("Value of y is "+this.y);
		System.out.println("Value of y is "+super.y);
		super.greet("Golu");
		this.greet("Monu");
		greet("GOLU");
		
	}
	
	
}
