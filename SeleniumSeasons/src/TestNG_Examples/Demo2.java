package TestNG_Examples;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo2 {
	
	
	@BeforeMethod
	public void setup()
	{
		
		System.out.println("Browser Started");
		System.out.println("App Launched");
	}
	
	@AfterMethod
	public void teardown()
	{
		System.out.println("Browser closed");
	}
	
	@Test(priority=2)
	public void logintest()
	{
		String s1="Livetech";
		String s2="Live";
		Assert.assertTrue(s1.equals(s2));
		//Assert=.assertTrue(false);
		System.out.println("Login successfull");
	}
	
	@Test(priority=1)
	public void registrationtest()
	{
		System.out.println("Registration successfull");
	}
	
	@Test(priority=3)
	public void forgotpasswordTest()
	{
		System.out.println("Forgot Password succesfull");
	}
	
	@Test(priority=4,dependsOnMethods="logintest")
	public void changepassword()
	{
		System.out.println("Password changed sucessfully");
	}

}
