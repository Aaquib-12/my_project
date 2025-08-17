package MultipleWindowHandles;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://livetech.in/");
		driver.manage().window().maximize();
		
		
		String HomewindowID=driver.getWindowHandle();
		driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();
		
		Thread.sleep(10000);
		
		
		Set<String> windowIDs=driver.getWindowHandles();
		
		Iterator<String> it=windowIDs.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			
			if(driver.getTitle().equals("LiveTech | Facebook"))
			{
				break;
			}
			
	 Thread.sleep(5000);
			
	 driver.findElement(By.xpath("//span[text()='Email address or phone number']/following-sibling::input")).sendKeys("Aaquib");			
	 Thread.sleep(10000);
	
	 driver.switchTo().window(HomewindowID);
	 
	 Thread.sleep(5000);
	 driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'instagram')]")).click();
	  
	  
	  windowIDs=driver.getWindowHandles();
	  it=windowIDs.iterator();
	  
	  
	  while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			
			if(driver.getTitle().equals("LiveTech Testingtools (@livetechqa) • Instagram photos and videos"))
			{
				break;
			}
		
	  driver.findElement(By.xpath("//h2[text()='livetechqa']")).click();
	  
	  Thread.sleep(3000);
	  
	  driver.switchTo().window(HomewindowID);
	  
	  driver.quit();
	  
		}
		}
	}
}
		
		
		
		
		
		
		
		
			
	
	
	
	
	

