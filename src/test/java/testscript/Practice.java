package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Practice extends Base{

	public static void main(String[] args) {
		Practice obj = new Practice();
		obj.browserInitialisation();
		obj.demo();
		

	}
	
	public void demo() {
		
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		
		//id
		WebElement entermsg = driver.findElement(By.id("single-input-field"));
		entermsg.click();
		entermsg.sendKeys("Testing");
		
		//css
		WebElement showmsg = driver.findElement(By.cssSelector("button#button-one")); //tag#id
		showmsg.click();
		
		WebElement valA = driver.findElement(By.cssSelector("input#value-a"));
		valA.click();
		valA.sendKeys("T1");
		
		driver.navigate().to("https://selenium.qabible.in/date-picker.php");
		
		 
	}

}
