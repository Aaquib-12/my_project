package browserlaunch;

import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo2 {

	public static void main(String[] args) {
		
	
//	System.setProperty("webdriver.gecko.driver", "C:\\jars\\geckodriver.exe");
	
		WebDriverManager.firefoxdriver().setup();
		new FirefoxDriver();
		
	}

}
