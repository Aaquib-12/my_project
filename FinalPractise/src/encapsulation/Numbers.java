package encapsulation;

public class Numbers {

	private int x,y;
	
	public void SetXY(int x, int y)
	{
		
		this.x=x;
		this.y=y;
		
	}
	
	public void GetXY()
	{
		System.out.println("x is "+ x);
		System.out.println("y is "+ y);
		
	}
	
}
