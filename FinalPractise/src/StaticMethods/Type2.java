package StaticMethods;

public class Type2 {
	
	//with return type with parameter
	
	
	public static int product(int a, int b)
	{
		
		return a*b;
		
	}
	
	
	public static void main(String[] args) {
		
		int c=Type2.product(10, 20);
		System.out.println("Product is :"+c);
		
	}

}
