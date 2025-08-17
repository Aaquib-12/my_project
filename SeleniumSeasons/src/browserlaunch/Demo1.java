package browserlaunch;

import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo1 {

	public static void main(String[] args) {
		
	//System.setProperty("webdriver.chrome.driver", "C:\\jars\\chromedriver-win64\\chromedriver.exe");

	WebDriverManager.chromedriver().setup();
	new ChromeDriver();
	
	
	}

}
