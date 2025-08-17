package methods;

public class MethodsDemo1 {
	
	
	
public static void main(String[] args) {
		
		MethodsDemo1 obj1= new MethodsDemo1();
		obj1.natSum(5);
		obj1.natSum(10);
		obj1.natSum(15);
		obj1.natSum(20);
		 
}
	
	
	public void natSum(int n)
	
	{
		
		int res=n*(n+1)/2;
		System.out.println("Sum of "+ n+ " Natural Number is "+res);
		
	}

	
	
	
}
