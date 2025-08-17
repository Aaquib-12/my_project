package inter_face;

public class EdgeDriver implements WebDriver {

	@Override
	public void get() {
		
		System.out.println("get Method by Edge Driver");
	}

	@Override
	public void click() {
		
		System.out.println("click Method by Edge Driver");
		
	}

	public void takepicture()
	{
		System.out.println("tske pictur method by Edge Driver");
	}
	
	public static void main(String[] args) {
		
		EdgeDriver driver = new EdgeDriver();
		driver.get();
		driver.click();
		driver.takepicture();
		driver.rightclick();
		WebDriver.doubleclick();
		
	}
	
}
