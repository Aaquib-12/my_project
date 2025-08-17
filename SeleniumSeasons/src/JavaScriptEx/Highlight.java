package JavaScriptEx;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Highlight {
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void highlightWebElement() throws InterruptedException
	{
		findElementBy("//input[@id='username']").sendKeys("Aaquib123");
		Thread.sleep(3000);
		findElementBy("//input[@id='password']").sendKeys("Aaquib12@");
		Thread.sleep(3000);
		findElementBy("//input[@id='login']").click();
		Thread.sleep(3000);
	}
	
	private WebElement findElementBy(String xpath) {
		
		WebElement element=null;
		element=driver.findElement(By.xpath(xpath));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;", element);
		return element;
	}

	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}
	
	
}
