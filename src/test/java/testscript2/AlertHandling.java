package testscript2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import testscript.Base;

public class AlertHandling extends Base{

	public static void main(String[] args) {
		AlertHandling obj = new AlertHandling();
		obj.browserInitialisation();
		//obj.simplealerts();
		//obj.confirmationAlert();
		obj.promptAlert();

	}
	
	//alert 3 types
	//1.Simple alert(only ok button with msg)
	//2.Confirmation alerts(msg with Ok and cancel buttons)
	//3.prompt alert (msg,input field,ok and cancel buttons)
	
	//interface to handle alerts - Alert interface
	
	public void simplealerts() {
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement clickmebtn = driver.findElement(By.xpath("//button[@onclick=\"jsAlert()\"]"));
		clickmebtn.click();
		Alert alert = driver.switchTo().alert();
		alert.accept(); //to click ok button in alert popup
		
	}
	public void confirmationAlert() {
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement click = driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]"));
		click.click();
		Alert alert = driver.switchTo().alert();
		//alert.dismiss(); // to click cancel button
		alert.accept();
		
		
	}
	public void promptAlert() {
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement click2 = driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
		click2.click();
		Alert alert2 = driver.switchTo().alert();
		alert2.sendKeys("Sree");
		alert2.accept();
		//alert2.dismiss();
		
	}

}
