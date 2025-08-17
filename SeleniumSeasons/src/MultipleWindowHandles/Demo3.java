package MultipleWindowHandles;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo3 {

	WebDriver driver;
	
	
	private void switchToWindow(String expectedTitle) {
	
		Set<String>	windowIds=driver.getWindowHandles();
		Iterator<String> it=windowIds.iterator();
		
		while(it.hasNext())
		{
		
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals(expectedTitle))
				
			break;
		}
		
		
	}
	
	@BeforeMethod
	public void setUp()
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://livetech.in/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void multipleWindowHandle() throws InterruptedException
	{
		String HomewindowId=driver.getWindowHandle();
		
		driver.findElement(By.xpath("https://livetech.in/")).click();
		
		switchToWindow("LiveTech | Facebook");
		
	driver.findElement(By.xpath("//span[text()='Email address or phone number']/following-sibling::input")).sendKeys("Aaquib");
    Thread.sleep(3000);
    
    driver.switchTo().window(HomewindowId);
    Thread.sleep(3000);
	
    driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'instagram')]")).click();
    Thread.sleep(3000);
    
    switchToWindow("LiveTech Testingtools (@livetechqa) • Instagram photos and videos");
    
    Thread.sleep(3000);
    driver.findElement(By.xpath("//h2[text()='livetechqa']")).click();
    Thread.sleep(3000);
    
    driver.switchTo().window(HomewindowId);
    Thread.sleep(3000);
    
		
	}
	
	
	
	
	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		
		Thread.sleep(3000);
		driver.quit();
	}
	
}
