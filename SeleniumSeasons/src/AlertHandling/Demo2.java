package AlertHandling;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/v4/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr573527");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("nApYhUr");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='btnLogin']")).click();
		Thread.sleep(5000);
		
		
		
		try
		{
			driver.switchTo().frame("ad_iframe");
			driver.findElement(By.xpath("//span[text()='Close']")).click();
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			driver.switchTo().defaultContent();
		}
		
		
		driver.findElement(By.xpath("//a[text()='Delete Customer']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='cusid']")).sendKeys("1242");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
		Thread.sleep(3000);
		
		Alert al=driver.switchTo().alert();
		
		if(al.getText().equals("Do you really want to delete this Customer?"))
		{
			al.accept();
		}
		
		Thread.sleep(3000);
		
		al=driver.switchTo().alert();
		if(al.getText().equals("You are not authorize to delete this customer!!"))
		{
			al.accept();
		}
		
		Thread.sleep(3000);
		
		driver.quit();
		
	}
	
	
}
