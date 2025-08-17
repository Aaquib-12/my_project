package DragAndDrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {
public static void main(String[] args) throws InterruptedException {
	
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://jqueryui.com/droppable/");
	driver.manage().window().maximize();
	
driver.switchTo().frame(0);	
Actions action=new Actions(driver);
action.dragAndDrop
(driver.findElement(By.xpath("//div[@id='draggable']")),driver.findElement(By.xpath("//p[text()='Drop here']")))
.build()
.perform();

Thread.sleep(3000);

driver.quit();
	
}
}
