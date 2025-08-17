package LinkTesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PepperFry {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(10000);
		
		
		WebElement block=driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
		
		List<WebElement> allLinks=block.findElements(By.tagName("a"));
		
		Thread.sleep(10000);
		
		
		try
		{
			
	   driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@name,'notification-frame')]")));
	// driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='webklipper-publisher-widget-container-notification-frame']")));
	   driver.findElement(By.xpath("//a[@class='close']")).click();	
		
		}
		
		catch(Exception e)
		{
			
			System.out.println(e.getMessage());
		}
		
		finally
		{
			
			driver.switchTo().defaultContent();
		}
		
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("window.scrollBy(0,7000);");
		js.executeScript("arguments[0].click;", allLinks.get(0));
		
		Thread.sleep(3000);
		
		driver.quit();
	
	}

}
