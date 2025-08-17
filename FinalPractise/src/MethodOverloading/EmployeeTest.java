package MethodOverloading;

public class EmployeeTest extends Employee {

	public static void main(String[] args) {
	
		Employee obj= new Employee();
		
		//obj.search(123);
		//obj.search("Aaquib");
		//obj.search(123, "Aaquib");
		obj.search("Aaquib", 123);
		
	
	}
	
}
