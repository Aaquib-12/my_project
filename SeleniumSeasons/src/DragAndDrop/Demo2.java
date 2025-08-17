package DragAndDrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo2 {
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://emicalculator.net/");
		driver.manage().window().maximize();
		
		
		Actions action=new Actions(driver);
		action.dragAndDropBy(driver.findElement
	(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and @style='left: 25%;']")), 80, 0)
	.pause(3000)
	.dragAndDropBy(driver.findElement
	(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and @style='left: 26.6667%;']")), 150, 0)
	.pause(3000)
	.dragAndDropBy(driver.findElement
	(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and @style='left: 66.6667%;']")), -110, 0)
	.pause(3000)
	
	.build()
	.perform();
	
		
		
		driver.quit();
	}

}
