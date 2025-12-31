package org.introclass;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class Actualdropdown {
	public static void main(String[] args) throws IOException, AWTException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com/"); 
		
		WebElement search =  driver.findElement(By.xpath("//input[@placeholder='Search Amazon']"));
		search.sendKeys("iphone 14 pro");
		
		
		Robot r = new Robot();
			r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);		
		
		
		WebElement ip14 =   driver.findElement(By.xpath("(//span[contains(text(),'iPhone 14')])[1]"));
		
			Actions act = new Actions(driver);
		
		act.contextClick(ip14).perform();

		Robot R = new Robot();
			R.keyPress(KeyEvent.VK_DOWN);  
			R.keyPress(KeyEvent.VK_ENTER); 
			R.keyRelease(KeyEvent.VK_ENTER);
		
			Thread.sleep(3000);
		
			String p = driver.getWindowHandle();
        Set<String> child = driver.getWindowHandles();
		
        for (String c : child) {
            if (!c.equals(p)) {
                	driver.switchTo().window(c);
               
               
                
                
            }
        }
		
		
		
		
		
		
		
		
		
		
		
		
		
	}	
	}

