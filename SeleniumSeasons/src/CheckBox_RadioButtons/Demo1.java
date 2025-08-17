package CheckBox_RadioButtons;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");
		driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		while(true)
		{
		
	if(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected())
			{
		       continue;
			}
	
		
	else if(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected())
			{
		     continue;
			}
	
	else if(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected())
{
	break;
	
}
	}
		
	Thread.sleep(3000);	
	driver.quit();	
		
		
	}
	
	
}
