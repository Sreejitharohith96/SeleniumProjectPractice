package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CssSelector extends Base{
	
	// 4 syntxes 
	 	// 1.Tag and ID(tag#id) 
	 	// 2.Tag and class(tag.classname) 
	 	// 3.Tag and Attribute(tag[attribute=value] 
	 	// 4.Tag,class,and Attribute(tag.classname[attribute=value] 
	  
	 	public void tagAndID() { 
	 		// 1.Tag and ID(tag#id) 
	 		
	 		WebElement entermessage = driver.findElement(By.cssSelector("input#single-input-field"));
	 		WebElement showmsg = driver.findElement(By.cssSelector("button#button-one"));
	  
	 		// https://selenium.qabible.in/simple-form-demo.php 
	 		
	 		WebElement entervalueA = driver.findElement(By.cssSelector("input#value-a")); 
	 		WebElement entervalueB = driver.findElement(By.cssSelector("input#value-b")); 
	 		WebElement gettotal = driver.findElement(By.cssSelector("button#button-two")); 
	 	} 
	  
	 	public void tagAndClassName() { 
	 		// 2.Tag and class(tag.classname) 
	  
	 		// same for 3 input fields-so we should not take this. 
	 		// If we want to enter value in the second field, if this value is given 
	 		// as the locator, it will assign value to the first field. 
	 		// WebElement 
	 		// datepicker=driver.findElement(By.cssSelector("input.form-control")); 
	  
	 		// WebElement datepicker=driver.findElement(By.cssSelector("button.btn 
	 		// btn-primary")); 
	  
	 		// btn btn-primary has space in between btn btn- 
	 		// so to identify the element, add a dot in place of space 
	 		// that is btn.btn-primary => 
	 		WebElement datepicker = driver.findElement(By.cssSelector("button.btn.btn-primary")); 
	 		// but here also 2 buttons have the same value-so we cannot take it. 
	  
	 		// accepted 
	 		WebElement enterdate = driver.findElement(By.cssSelector("input.form-control.datepicker")); 
	 		// https://selenium.qabible.in/jquery-dual-list.php 
	 		WebElement add = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-info.add")); 
	 		WebElement addall = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-success.addAll")); 
	 		WebElement remove = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-warning.remove")); 
	 		WebElement removeall = driver.findElement(By.cssSelector("button.btn.btn-sm.btn-block.btn-warning.remove")); 
	 	} 
	  
	 	public void tagAndAttribute() { 
	 		// 3.Tag and Attribute(tag[attribute=value] 
	 		WebElement showdate = driver.findElement(By.cssSelector("button[id='button-one']")); 
	 		WebElement enterdates = driver.findElement(By.cssSelector("input[name='daterange']")); 
	 	} 
	  
	 	public void tagClassAndAttribute() { 
	 		// 4.Tag,class,and Attribute-(tag.classname[attribute=value] 
	 		WebElement enterdate = driver.findElement(By.cssSelector("input.form-control.datepicker[id='single-input-field']")); 
	 		WebElement showdate = driver.findElement(By.cssSelector("button.btn.btn-primary[id='button-one']")); 
	 	} 
	  
	 	public static void main(String[] args) { 
	 		// TODO Auto-generated method stub 
	  
	 	} 
	  
	 }

