package inter_face;

public interface WebDriver {

	
	public void get();
	public void click();
	
	public static void doubleclick()
	{
		System.out.println("Double Click");
	}
	
	public default void rightclick()
	{
		System.out.println("Right Click");
	}
	
}
