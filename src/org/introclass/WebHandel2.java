package org.introclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebHandel2 {
	public static void main(String[] args) throws AWTException, InterruptedException {
   	 WebDriver driver = new ChromeDriver();
   	 
   	 driver.get("https://www.myntra.com/");
   	 driver.manage().window().maximize();
  WebElement search  = 	 driver.findElement(By.xpath("//input[@class='desktop-searchBar']"));
   
  search.sendKeys("toys")	;
  
  WebElement searchbtn  = 	 driver.findElement(By.xpath("//span[contains(@class,'desktop-iconSearch')]"));
   	 
  searchbtn.click();
   
  WebElement toy  = driver.findElement(By.xpath("//img[@title='OPINA Kids Off Road Remote Control Car']"));
  toy.click();
   	 
  
  String parent = driver.getWindowHandle();
  
  Set<String> win = driver.getWindowHandles();
  for (String x : win) {
      if (!x.equals(parent)) {
          driver.switchTo().window(x);
      }
  }
  
  Thread.sleep(7000);
  
  
   
  WebElement atb  = driver.findElement(By.xpath("//div[contains(@class,'pdp-add-to-bag')]"));
  atb.click();
  
  Thread.sleep(7000);

  
  WebElement	atbclick = 	driver.findElement (By.xpath("//span[@class='myntraweb-sprite desktop-iconBag sprites-headerBag']"));
 atbclick.click();
 
 Thread.sleep(2000);
 WebElement price  = driver.findElement(By.xpath("//span[text()='1,147']"));
 System.out.println(price.getText());
 
	}
}