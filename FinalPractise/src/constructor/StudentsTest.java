package constructor;

public class StudentsTest {

	public static void main(String[] args) {

		
		Students s1=new Students("Sheikh",125,99.9f);
		s1.display();
		
		Students s2= new Students(124,99.9f,"Ahmed");
		s2.display();
		
		Students s3=new Students();
		s3.display();
		
		
		
		
	}

}
