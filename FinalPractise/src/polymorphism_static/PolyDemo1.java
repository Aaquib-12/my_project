package polymorphism_static;

public class PolyDemo1 {

	public static void main(String[] args) {

		Sum obj= new Sum();
		obj.add(10, 20);
		obj.add(20.5, 15.5);
		obj.add(3300022000l, 2200044000l);
		obj.add(21.5f, 30.5f);
		obj.add(20,30,50);
	}

}
