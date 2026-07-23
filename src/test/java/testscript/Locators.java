package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locators extends Base{

	public static void main(String[] args) {
		Locators l = new Locators();
		l.browserInitialisation();
		l.id();
		

	}
	public void id() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		//WebElement webelementname = driver.findElement(By.locator("locator value"));
		WebElement message = driver.findElement(By.id("single-input-field"));
		message.sendKeys("Test");
		WebElement btn = driver.findElement(By.id("button-one"));
		btn.click();
		}
	
	public void name() { 
		  
 		WebElement daterange = driver.findElement(By.name("daterange")); 
 		driver.navigate().to("https://selenium.qabible.in/bootstrap-dual-list.php"); 
 		WebElement listbox1 = driver.findElement(By.name("duallistbox_demo1[]_helper1")); 
 		WebElement listbox2 = driver.findElement(By.name("duallistbox_demo1[]_helper2")); 
 		driver.navigate().to("selenium.qabible.in/jquery-date-picker.php"); 
 		WebElement fromdatepicker = driver.findElement(By.name("from")); 
 	} 
  
 	public void className() { 
 		WebElement enterDates = driver.findElement(By.className("form-control")); 
 		// https://selenium.qabible.in/date-picker.php 
 		// avoid values with space in className, can handle this in cssSelector 
 		WebElement bootstrapDate = driver.findElement(By.className("form-control datepicker")); 
  
 	} 
  
 	public void linkText() // to locate links 
 	{ 
 		WebElement bootstrap = driver.findElement(By.linkText("Bootstrap Date Picker")); 
 		// https://selenium.qabible.in/simple-form-demo.php 
 		WebElement simpleformdemo = driver.findElement(By.linkText("Simple Form Demo")); 
 		WebElement checkboxdemo = driver.findElement(By.linkText("Checkbox Demo")); 
 		WebElement radiobuttonsdemo = driver.findElement(By.linkText("Radio Buttons Demo")); 
  
 	} 
 	 
 	//used in case of lengthy linktext 
  
 	public void partialLinkText() { 
 		WebElement bootstrap = driver.findElement(By.linkText("Bootstrap Date")); // give partial link text 
 		// https://selenium.qabible.in/simple-form-demo.php 
 		WebElement simpleformdemo = driver.findElement(By.partialLinkText("Simple Form")); 
 		WebElement checkboxdemo = driver.findElement(By.linkText("Checkbox")); 
 		WebElement radiobuttonsdemo = driver.findElement(By.linkText("Radio Buttons")); 
  
 	} 

}
