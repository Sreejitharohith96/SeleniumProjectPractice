package testscript2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import testscript.Base;

public class CheckboxHandling extends Base{

	public static void main(String[] args) {
		//can select multiple options
		//can deselct checkbox
		CheckboxHandling cb = new CheckboxHandling();
		cb.browserInitialisation();
		//cb.checkbox();
		cb.isselected();

	}
	public void checkbox() {
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement checkboxdemo = driver.findElement(By.xpath("//input[@id='gridCheck']"));
		checkboxdemo.click();
		System.out.println("Checkbox selcted");
		
		}
	public void isselected() {
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement checkboxdemo = driver.findElement(By.xpath("//input[@id='gridCheck']"));
		if(checkboxdemo.isSelected()) {
			System.out.println("Checkbox is already selected");
		}
		else {
			checkboxdemo.click();
		}
	}

}
