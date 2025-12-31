package org.introclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebHandling {
     public static void main(String[] args) throws AWTException, InterruptedException {
    	 WebDriver driver = new ChromeDriver();
    	 
    	 driver.get("https://www.flipkart.com/");
    	 
    	WebElement search =  driver.findElement(By.name("q"));
    	search.sendKeys("iphone 16");
    	
    	Robot r = new Robot();
    	 r.keyPress(KeyEvent.VK_ENTER);
    	r.keyRelease(KeyEvent.VK_ENTER);
    	
    	
    	 WebElement iphone =  driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 128 GB)']"));
    	 iphone.click();
    	 
    	 
    	 Thread.sleep(5000);
    	 
    	 
    	 Set<String> allWindows = driver.getWindowHandles();

         for (String eachWindow : allWindows) {
             System.out.println(eachWindow);
             
             
             WebElement  text=    driver.findElement(By.xpath("(//div[text()='₹69,900'])[1]"));
            System.out.println(text.getText());
             
             
         }

     }
 }






