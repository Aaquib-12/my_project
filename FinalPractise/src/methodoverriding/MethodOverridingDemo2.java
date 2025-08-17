package methodoverriding;

public class MethodOverridingDemo2 {

	public static void main(String[] args) {
	     //	case 1
	     //	P obj= new P();
		
	    //case2	
		//C obj=new C();
		
		//case3 invalid
		//C obj=new P();
		
		//case4
		
		P obj=new C();
		
		obj.m1();
		System.out.println(obj.x);
		

	}

}
