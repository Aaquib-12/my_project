package MouseHover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo3 {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://licindia.in/");
		driver.manage().window().maximize();
		
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[text()=' Customer Services']")))
		.pause(3000)
		.moveToElement(driver.findElement(By.xpath("//a[text()='Premium Payment']")))
		.pause(3000)
		.click(driver.findElement(By.xpath("//a[text()='Payment at Cash Counter']")))
		.build()
		.perform();
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
	}
	

}
