package StaticMethods;

public class Type3 {
	
	// with return type without parameter
	
	public static int product()
	{
		int a=10, b=20;
		int c= a*b;
		
		return c;
	}
	
	
	public static void main(String[] args) {
		
		int x=Type3.product();
		
		System.out.println("Product is :"+x);
	}

}
