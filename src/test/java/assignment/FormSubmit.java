package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import testscript.Base;

public class FormSubmit extends Base{

	public static void main(String[] args) {
		FormSubmit fs = new FormSubmit();
		fs.browserInitialisation();
		fs.form();
		

	}
	public void form() {
		driver.navigate().to("https://selenium.qabible.in/form-submit.php");
		WebElement firstname = driver.findElement(By.xpath("//input[@id='validationCustom01']"));
		firstname.click();
		firstname.sendKeys("Sreejitha");
		
		WebElement lastname = driver.findElement(By.xpath("//input[@id='validationCustom02']"));
		lastname.click();
		lastname.sendKeys("Rohith");
		
		WebElement username = driver.findElement(By.xpath("//input[@id='validationCustomUsername']"));
		username.click();
		username.sendKeys("sree");
		
		WebElement city = driver.findElement(By.xpath("//input[@id='validationCustom03']"));
		city.click();
		city.sendKeys("TVM");
		
		WebElement state = driver.findElement(By.xpath("//input[@id='validationCustom04']"));
		state.click();
		state.sendKeys("KL");
		
		WebElement zipcode = driver.findElement(By.xpath("//input[@id='validationCustom05']"));
		zipcode.click();
		zipcode.sendKeys("sree");
		
		WebElement acpt = driver.findElement(By.xpath("//input[@id='invalidCheck']"));
		acpt.click();
		
		WebElement submit = driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
		submit.click();
	}

}
