package methods;

public class MethodsDemo2 {

	
	
public static void main(String[] args) {
	
	MethodsDemo2 obj1=new MethodsDemo2();
	System.out.println(obj1.natSum(5));
	System.out.println(obj1.natSum(10));
	System.out.println(obj1.natSum(15));
	
}	
	
		
public int natSum(int n)
{
	
	int res=n*(n+1)/2;
	
	return res;
		
}
	
	
}
