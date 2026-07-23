package testscript2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import testscript.Base;

public class RadioButtonHandling extends Base{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RadioButtonHandling rb = new RadioButtonHandling();
		rb.browserInitialisation();
		//rb.radioButton();
		rb.radiobuttonHandling();
		//rb.browserQuitandClose();

	}
	
	public void radioButton() {
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement female = driver.findElement(By.xpath("//input[@id='inlineRadio2']"));
		female.click();
		
		WebElement showselectervalue = driver.findElement(By.xpath("//button[@id='button-one']"));
		showselectervalue.click();
		
		//isSelected - to verify already selected or not.
		//isEnabled - to verify radio button enabled or not
		//isDisplayed - to verify radiobutton is displayed or not
		//all above return boolean
		
	}
	
	 public void radiobuttonHandling() {
		 driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
//			WebElement female = driver.findElement(By.xpath("//input[@id='inlineRadio2']"));
//			if(female.isSelected()) {
//				System.out.println("female radio button is already selected");
//			}
//			else {
//				female.click();
//			}
			
			WebElement male = driver.findElement(By.id("inlineRadio1"));
			if (male.isDisplayed()) {
				System.out.println("male is selected");
				
			}
			else if (male.isEnabled() != true) {
				System.out.println("button is disabled");
				
			}
			else {
				male.click();
			}
	 }

}
