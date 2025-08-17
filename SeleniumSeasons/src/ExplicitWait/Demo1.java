package ExplicitWait;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {

	public static void main(String[] args) {
		
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://bonigarcia.dev/selenium-webdriver-java/slow-calculator.html");
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
    
	driver.findElement(By.xpath("//span[text()='1']")).click();
	driver.findElement(By.xpath("//span[text()='+']")).click();	
	driver.findElement(By.xpath("//span[text()='2']")).click();
	driver.findElement(By.xpath("//span[text()='=']")).click();
	
	
	WebDriverWait myWait=new WebDriverWait(driver, 30);
	
	myWait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("//span[@id='spinner']"))));
	
	
	System.out.println(driver.findElement(By.xpath("//div[@class='screen']")).getText());	
	
	
	driver.quit();
	
	}
	
	
	
}
