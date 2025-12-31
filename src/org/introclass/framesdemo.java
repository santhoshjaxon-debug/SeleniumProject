package org.introclass;

import java.awt.Frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class framesdemo {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.guru99.com/test/drag_drop.html");
	
		
	
	WebElement bttn=    driver.findElement(By.xpath("(//a[contains(text(),'BANK')])[1]"));
	WebElement target = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
	
	
	
	
	Actions a = new Actions(driver);
	a.dragAndDrop(bttn, target).perform();
	
	
	
	Thread.sleep(9000);

	
	WebElement bts1=    driver.findElement(By.xpath("(//a[contains(@class,'button-orange')])[2]"));
	WebElement tar2=	driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
	
	
		
	Actions b = new Actions(driver);
	b.dragAndDrop(bts1, tar2).perform();
	
	
	Thread.sleep(9000);
	
	
	
	
	
	
	
}
}
