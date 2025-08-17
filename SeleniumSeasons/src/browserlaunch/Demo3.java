package browserlaunch;

import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo3 {

	public static void main(String[] args) {
		
		//System.setProperty("webdriver.edge.driver", "C:\\jars\\msedgedriver.exe");
		
		
		WebDriverManager.edgedriver().setup();
		new EdgeDriver();
		
		
	}
	
}
