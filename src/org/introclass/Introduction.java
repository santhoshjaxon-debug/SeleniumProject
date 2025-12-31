package org.introclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


public class Introduction {
public static void main(String[] args) {
	
	
	WebDriver d = new EdgeDriver ();
	
	d.get("https://www.naukri.com/");
	
	d.manage().window().maximize();
	
	d.findElement(By.id("login_Layer")).click();
	
	WebElement logintxt= d.findElement(By.id("text"));
	d.findElement(By.id("text")).click();
	logintxt.sendKeys("santhoshg");
	
		WebElement s= d.findElement(By.id("email"));
}	
	
	
}
