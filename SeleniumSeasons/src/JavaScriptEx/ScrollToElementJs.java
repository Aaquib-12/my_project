package JavaScriptEx;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollToElementJs {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
		
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	
	WebElement element=driver.findElement(By.xpath("//span[text()='Best Sellers in Clothing & Accessories']"));
		
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView();", element);
	
	Thread.sleep(3000);
	
	driver.quit();
		
	}
	
	
	
}
