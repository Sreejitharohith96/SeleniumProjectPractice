package assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import testscript.Base;

public class LoginForm extends Base{

	public static void main(String[] args) {
		LoginForm lf = new LoginForm();
		lf.browserInitialisation();
		lf.login();
		

	}
	public void login() {
		driver.navigate().to("https://webdriveruniversity.com/Login-Portal/index.html?");
		WebElement un = driver.findElement(By.xpath("//input[@id='text']"));
		un.click();
		un.sendKeys("sreejitha@gmail.com");
		
		WebElement pw = driver.findElement(By.xpath("//input[@id='password']"));
		pw.click();
		pw.sendKeys("sree123");
		
		WebElement btn = driver.findElement(By.id("login-button"));
		btn.click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		
		
	}

}
