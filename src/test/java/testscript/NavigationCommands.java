package testscript;

public class NavigationCommands extends Base{

	public static void main(String[] args) {
		NavigationCommands nc = new NavigationCommands();
		nc.browserInitialisation();
		nc.navigationCommands();
		nc.browserQuitandClose();
		
	}
	public void navigationCommands() {
		driver.navigate().to("https://www.flipkart.com/"); //navigate to another URL
		driver.navigate().back(); //got to previous page 
		driver.navigate().forward();
		driver.navigate().refresh();
		
	}


}
