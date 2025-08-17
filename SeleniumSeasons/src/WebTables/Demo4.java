package WebTables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo4 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		
		
		WebElement table =driver.findElement(By.xpath("//table[@class='zebra fw tb-theme']/tbody"));
		
		List<WebElement> rows=table.findElements(By.tagName("tr"));
		
		
		for(WebElement row: rows)
		{
			
			List<WebElement> cols=row.findElements(By.tagName("td"));
			
			
			for(WebElement col:cols)
			{
				System.out.print(col.getText()+"\t");
			}
			System.out.println();
		}
		
		Thread.sleep(3000);
		driver.quit();
	}
	
	
}
