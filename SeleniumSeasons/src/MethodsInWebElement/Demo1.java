package MethodsInWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {
public static void main(String[] args) throws InterruptedException {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://adactinhotelapp.com/");
	driver.manage().window().maximize();
	
	driver.findElement(By.id("username")).sendKeys("Aaquib123");
	Thread.sleep(3000);
	
	driver.findElement(By.id("password")).sendKeys("Aaquib12@");
	Thread.sleep(3000);
	
	driver.findElement(By.id("password")).clear();
	Thread.sleep(3000);
	
	driver.findElement(By.id("login")).click();
	Thread.sleep(3000);
	
	System.out.println(driver.findElement(By.id("password_span")).getText());
	//System.out.println(driver.findElement(By.id("password_span")).getAttribute("class"));
	System.out.println(driver.findElement(By.id("password_span")).getAttribute("src"));
	System.out.println(driver.findElement(By.id("password_span")).getCssValue("color"));
	
	driver.quit();
	
	
}
}
