package MethodOverloading;

public class Sample {
	
	
	public void m1(Object a)
	{
		System.out.println("I am m1 Object Method "+a );
	}

	public void m1(String a)
	{
		System.out.println("I am m1 String Method "+a );
	}
	
	public void sum(int a, float b)
	{
		System.out.println("Sum1 is "+(a+b));
	}
	
	public void sum(float a, int b)
	{
		System.out.println("Sum2 is "+(a+b));
	}

	public static void main(String[] args) {
		
		Sample s1=new Sample();
		//s1.m1("Hello");
		//s1.m1(new Object());
		s1.m1(null);
		//s1.sum(10, 20);//ambiguous
		s1.sum(20.5f, 10);
		s1.sum(20, 10.5f);
	//	s1.sum(20.25f, 20.5f); //not applicable
		
	}
	
}
