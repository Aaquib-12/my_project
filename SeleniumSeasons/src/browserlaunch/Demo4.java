package browserlaunch;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo4 {

	public static void main(String[] args) {
		
		
		//method1
	//	System.setProperty("webdriver.chrome.driver", "C:\\jars\\chromedriver-win64\\chromedriver.exe");
		
		
		//method2
		WebDriverManager.chromedriver().setup();
		new ChromeDriver();
		
	}
	
	
	
	
}
