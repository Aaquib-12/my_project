package NonStaticMethods;

public class Type4 {
	
	
	// without return type with parameter
	
	public void product(int a, int b)
	{
	  int c=a*b;
		System.out.println("Product is : "+c);
	}

	
	public static void main(String[] args) {
		
		Type4 obj = new Type4();
		obj.product(10, 20);
		
	}
}
