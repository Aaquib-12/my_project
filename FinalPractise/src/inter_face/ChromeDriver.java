package inter_face;

public class ChromeDriver implements WebDriver {

	@Override
	public void get() {
		
		System.out.println("get Method by Chrome Driver");
	}

	@Override
	public void click() {
		System.out.println("click Method by Chrome Driver");
		
	}

	public void screenshot()
	{
		System.out.println("Screenshot Method By Chrome Driver");
	}
	
	public static void main(String[] args) {
	
		ChromeDriver driver= new ChromeDriver();
		driver.get();
		driver.click();
		driver.screenshot();
		driver.rightclick();
		WebDriver.doubleclick();
		
		
		
	}
	
}
