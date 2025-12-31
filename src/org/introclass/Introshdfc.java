package org.introclass;

import java.awt.AWTException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Introshdfc {

	public static void main(String[] args) throws AWTException   {  
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
	WebElement alert = 	driver.findElement(By.xpath("//a[contains(text(),'Alert with Text')]"));
	alert.click();												
	
	WebElement button = 	driver.findElement(By.xpath("//button[contains(text(),'prompt ')]"));
	button.click();
	
	
	Alert a = driver.switchTo().alert();
	a.sendKeys("santhosh");
	
	a.accept();
	
	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
