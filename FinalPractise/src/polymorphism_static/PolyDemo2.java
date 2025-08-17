package polymorphism_static;

public class PolyDemo2 {

	public static void main(String[] args) {

		Clock obj = new Clock();
		//obj.setClock(9);
		//obj.setClock(12, 3);
	    obj.setClock(12, 5, 3);
		obj.getClock();
		
	}

}
