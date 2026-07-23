package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import testscript.Base;

public class ContactForm extends Base{

	public static void main(String[] args) {
		ContactForm cf = new ContactForm();
		cf.browserInitialisation();
		cf.contactForm();
		

	}
	public void contactForm() {
		
		driver.navigate().to("https://webdriveruniversity.com/Contact-Us/contactus.html");
		WebElement firstname = driver.findElement(By.xpath("//input[@name='first_name']"));
		firstname.click();
		firstname.sendKeys("Sreejitha");
		
		WebElement lastname = driver.findElement(By.xpath("//input[@name='last_name']"));
		lastname.click();
		lastname.sendKeys("Rohith");
		
		WebElement email = driver.findElement(By.xpath("//input[@name='email']"));
		email.click();
		email.sendKeys("sree@oq.com");
		
		WebElement comments = driver.findElement(By.xpath("//textarea[@placeholder=\"Comments\"]"));
		comments.click();
		comments.sendKeys("testing");
		
		WebElement submit = driver.findElement(By.xpath("//input[@type=\"submit\"]"));
		submit.click();
		
		
	}

}
