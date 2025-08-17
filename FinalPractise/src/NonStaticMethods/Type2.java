package NonStaticMethods;

public class Type2 {
	
	
	//with return type with parameter
	
	
	protected int product(int a, int b)
	{
		
		return a*b;
	}
	
	public static void main(String[] args) {
		
		
		Type2 obj = new Type2();
		int c=obj.product(10, 20);
		
		System.out.println("Product is :"+c);
	}

}
