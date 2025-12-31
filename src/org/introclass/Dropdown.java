package org.introclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdown {
public static void main(String[] args) throws AWTException {
	WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");	
		
		
	WebElement t = 	driver.findElement(By.id("APjFqb"));
			t.sendKeys("gmail");
			
		Robot r = new Robot();
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		
		
}
}

