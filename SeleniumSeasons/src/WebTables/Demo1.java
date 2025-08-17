package WebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		
		
		String part1="//table/tbody/tr[";
		String part2="]/td[1]";
		//  //table/tbody/tr[1]/td[1]

		for(int i=1;i<=36;i++)
		{
			
			System.out.println(driver.findElement(By.xpath(part1+i+part2)).getText());
		}
		
		
		Thread.sleep(3000);
		driver.quit();
		
		
	}
	
	
	
}
