package MethodsInWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo3 {

	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		driver.get("http://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		System.out.println(driver.findElement(By.className("build_title")).getCssValue("font-weight"));
		System.out.println(driver.findElement(By.xpath("//td[contains(text(),'Username')]")).getCssValue("font-weight"));
		
		driver.findElement(By.linkText("New User Register Here")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("Submit")).submit();
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
	}
	
	
}
