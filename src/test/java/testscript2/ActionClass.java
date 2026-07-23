package testscript2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import testscript.Base;

public class ActionClass extends Base{

	public static void main(String[] args) {
		ActionClass ac = new ActionClass();
		ac.browserInitialisation();
		//ac.dragAndDrop();
		//ac.rightClick();
		//ac.mouseHover();
		//ac.doubleClick();
ac.click();
	}
	
	public void dragAndDrop() {
		
		//actions class- used to perform advaced used interactions/complex user interaction
		//eg:right click,drag drop,mouse hover,double click
		
		//syntax = Actions obj = new Actions(driver);
		//.perform() should be mandatorily called to perform the action
		
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragn1 = driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		WebElement dotbox = driver.findElement(By.xpath("//div[@id=\"mydropzone\"]"));
		Actions action = new Actions(driver);
		action.dragAndDrop(dragn1, dotbox).perform();
		
	}
	
	public void rightClick() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragn1 = driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions action = new Actions(driver);
		//methods used to perform rightclick = contextClick
		action.contextClick(dragn1).perform();
		
	}
	
	public void mouseHover() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement otherhover = driver.findElement(By.xpath("//a[@id=\"others\"]"));
		Actions action = new Actions(driver);
		//mouse hover method = moveToElement()
		action.moveToElement(otherhover).perform();
		
	}
	
	public void doubleClick() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement draggable = driver.findElement(By.xpath("//h4[text()=\"Draggable Items List\"]"));
		Actions action = new Actions(driver);
		//double click method = doubleClick();
		action.doubleClick(draggable).perform();
		
	}
	public void click() {
		
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement message = driver.findElement(By.id("single-input-field"));
		message.sendKeys("Test");
		WebElement btn = driver.findElement(By.id("button-one"));
		Actions action = new Actions(driver);
		//if normal click is not working, can use click from actiion class. 
		action.click(btn).perform();
	}

}
