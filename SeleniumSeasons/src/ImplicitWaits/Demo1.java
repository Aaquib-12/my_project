package ImplicitWaits;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		//Thread.sleep(5000);
		//driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Aaquib");
		driver.findElement(By.xpath("//input[@name='firstname' and @type='text']")).sendKeys("Aaquib");
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Sheikh");
		//driver.findElement(By.xpath("//input[@id='u_3_b_MO']")).sendKeys("Aaquib");
		
		driver.quit();
		
		
	}
	
	
	
	
	
}
