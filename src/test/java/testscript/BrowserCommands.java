package testscript;

public class BrowserCommands extends Base{
	
	public void browserCommands() {
		//String title = driver.getTitle();
		//System.out.println(title);
		
		//String url = driver.getCurrentUrl();
		//System.out.println(url);
		
		String page = driver.getPageSource(); //get the HTML of the current page
		System.out.println(page);
	}

	public static void main(String[] args) {
		BrowserCommands bc = new BrowserCommands();
		bc.browserInitialisation();
		bc.browserCommands();
		bc.browserQuitandClose();

	}

}
