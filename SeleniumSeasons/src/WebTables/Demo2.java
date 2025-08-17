package WebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo2 {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		
		String part1="//table/tbody/tr["; 
        String part2="]/td[";  
		String part3="]";  
		
		
		// //table/tbody/tr[1]/td[1]
		// flow===> row1-column1, row2-column1,row3-coulmn1. row4-column1,.....row36-coumn1
		// row1-column2,row2-column2,row3-column2,row4-column2......row36-column2
		
		for(int i=1;i<=36;i++)
		{
			
          for(int j=1;j<=8;j++)
          {
        	  
        	  System.out.print(driver.findElement(By.xpath(part1+i+part2+j+part3)).getText()+"\t");
          }
			
		    System.out.println();	
	    }
		
		Thread.sleep(3000);
		driver.quit();
		
		}
	
	
}
