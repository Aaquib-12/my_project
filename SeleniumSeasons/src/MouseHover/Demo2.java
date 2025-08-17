package MouseHover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo2 {

	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://licindia.in/");
		
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void mouseHover() throws InterruptedException
	{
		
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[text()=' Customer Services']")))
		.pause(3000)
		.moveToElement(driver.findElement(By.xpath("//a[text()='Premium Payment']")))
		.pause(3000)
		.click(driver.findElement(By.xpath("//a[text()='Payment at Cash Counter']")))
		.build()
		.perform();
		
		Thread.sleep(3000);
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		
		driver.quit();
		
	}
	
	
	
	
	
	
	
	
}
