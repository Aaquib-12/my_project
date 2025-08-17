package MethodsInWebDriver1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo3 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	//	System.out.println(driver.getWindowHandle());
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("New User Register Here")).click();
		Thread.sleep(3000);
		
		System.out.println(driver.getWindowHandles());
		
		Thread.sleep(3000);
		driver.quit();
		
	}
	
	
	
	
}
