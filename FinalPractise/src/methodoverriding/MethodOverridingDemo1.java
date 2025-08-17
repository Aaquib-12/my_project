package methodoverriding;

public class MethodOverridingDemo1 {

	public static void main(String[] args) {
		
		//Sample obj= new Sample();
		//Demo obj= new Demo();
		Sample obj=new Demo();
		
		obj.greet("Golu");
		obj.bye();

	}

}
