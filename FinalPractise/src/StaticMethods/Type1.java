package StaticMethods;

public class Type1 {
	
	
	// without return type without parameter
	
	public static void product()
	{
		
		int a=10; int b=20;
		
		int c=a*b;
		System.out.println("Product is :"+c);
		
	}
	
	public static void main(String[] args) {
		
		
	   product();
	   Type1.product();
	  	
		
	}

}
