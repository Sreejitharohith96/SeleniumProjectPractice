package testscript;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	public WebDriver driver;
	
	public void browserInitialisation() {
		driver = new ChromeDriver();
		driver.get("https://selenium.qabible.in/");
		driver.manage().window().maximize();
		
		
	}
	public void browserQuitandClose() {
		driver.quit(); //entire window close
		//driver.close(); //close only parent window
		
	}

	public static void main(String[] args) {
		Base b = new Base();
		b.browserInitialisation();
		

	}

}
