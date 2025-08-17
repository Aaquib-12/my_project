package NonStaticMethods;

public class Type3 {

	// with return type without parameter
	
	
	public int product()
	{
		int a=10,b=20;
		
		int c=a*b;
		return c;
		
	}
	
	public static void main(String[] args) {
		
		Type3 obj = new Type3();
		int x=obj.product();
		System.out.println("Product is :"+x);
	}
	
}
