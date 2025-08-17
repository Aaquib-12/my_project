package ExceptionHandling;

public class InvalidAgeException extends RuntimeException{

	public InvalidAgeException()
	{
		
		super("Invalid age...please register when you are 18");
	}
	
	
	
}
