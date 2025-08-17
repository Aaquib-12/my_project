package AlertHandling;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {

	
public static void main(String[] args) throws InterruptedException {
	
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//input[@name='proceed']")).click();
	
	Thread.sleep(3000);
	
	Alert al=driver.switchTo().alert();
	
	if(al.getText().equals("Please enter a valid user name"))
	{
		al.accept();
	}
	
	
	
	Thread.sleep(3000);
	
	driver.quit();
	
}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
