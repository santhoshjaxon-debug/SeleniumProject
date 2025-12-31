package org.introclass;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Frames99guru {
public static void main(String[] args) {
	
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.guru99.com/test/guru99home/");
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	
	
	
	

	WebElement f =		driver.findElement(By.id("a077aa5e"));
		driver.switchTo().frame(f);
		
		
	WebElement g =			driver.findElement(By.xpath("//a[@href='http://www.guru99.com/live-selenium-project.html']"));		
	g.click();
	
	WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20)); 
	
	w.until(ExpectedConditions.alertIsPresent());
	
	Alert a  = driver.switchTo().alert();
	a.accept();
	
}
}
