package testscript2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import testscript.Base;

public class DropdownHandling extends Base{

	public static void main(String[] args) {
		DropdownHandling dh = new DropdownHandling();
		dh.browserInitialisation();
		//dh.visibleText();
		dh.index();

	}
	
	public void visibleText() {
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		//select class provided by selenium to handle dropdowns
		//dropdown can be 2 types 1. standard dropdowns,2.custom dropdowns
		//Std dropdown - used to create stg drpdown - use tagname is Select
		
		//custom dropdown
		//all other tagnames except Select are custom dropdowns
		
		WebElement selectcolor = driver.findElement(By.xpath("//select[@id=\"single-input-field\"]"));
		//syntax = Select objname=new Select(Webelementname);
		Select select = new Select(selectcolor);
		//3method,selectByvisibletext,selectByvalue,selectByindex
		
		select.selectByVisibleText("Red");
		
	}
	
	public void value() {
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement selectcolor = driver.findElement(By.xpath("//select[@id=\"single-input-field\"]"));
		Select select = new Select(selectcolor);
		select.selectByValue("Yellow");
	}
	
	public void index() {
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement selectcolor = driver.findElement(By.xpath("//select[@id=\"single-input-field\"]"));
		Select select = new Select(selectcolor);
		select.selectByIndex(3);
		
	}

}
