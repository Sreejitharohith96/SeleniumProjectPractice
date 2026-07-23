package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Xpath extends Base{

	//2 types of xpath-absolute xpath and relative xpath 
	 	// absolute xpath starts from root node (may break easily) 
	 	// starts with / (single slash) 
	 	// path is lengthy 
	  
	 	// relative xpath- can start from middle or anywhere in the DOM 
	 	// path is short 
	 	// starts with // (double slash) 
	  
	 	public void relativeXpath() { 
	 		// tagname[@attribute='value'] 
	 		WebElement enterdate = driver.findElement(By.xpath("//input[@id='single-input-field']")); 
	 		WebElement showdate = driver.findElement(By.xpath("//button[@id='button-two']")); 
	 	} 
	 	 
	 	public void text() { 
	 		//tagname[text()='value'] 
	 		 
	 		WebElement showmessage = driver.findElement(By.xpath("//button[text()='Show Message']")); 
	 		WebElement gettotal = driver.findElement(By.xpath("//button[text()='Get Total']")); 
	  
	 	} 
	 	public void containswithattribute() { 
	 		//tagname[contains(@attribute,'value')] 
	 		 
	 		WebElement entermessage=driver.findElement(By.xpath("//input[contains(@id,'gle-input-field')]")); 
	 		WebElement entervalueA=driver.findElement(By.xpath("//input[contains(@id,'alue-b')]")); 
	 		 
	 	} 
	 	 
	 	public void containswithtext() { 
	 		//tagname[contains(text(),'value')] 
	 WebElement showmessage=driver.findElement(By.xpath("//button[contains(text(),'Show Mes')]")); 
	 		 
	 	} 
	 	 
	 	public void startswithattribute() 
	 	{ 
	 		//tagname[starts-with(@attribute,'value')] 
	 		WebElement entermessage=driver.findElement(By.xpath("//input[starts-with(@id,'single-input-field')]")); 
	 	} 
	 	 
	 	public void startswithtext() 
	 	{ 
	 		//tagname[starts-with(text(),'value')] 
	 		WebElement gettotal=driver.findElement(By.xpath("//button[starts-with(text(),'Get')]")); 
	 	} 
	 	 
	 	public void and() 
	 	{ 
	 		//tagname[@attribute='value' and @attribute='value'] 
	 		WebElement entermessage=driver.findElement(By.xpath("//input[@id='single-input-field' and @placeholder='Message']")); 
	 	} 
	  
	 	public static void main(String[] args) { 
	  
	 	} 
	  
	 }

