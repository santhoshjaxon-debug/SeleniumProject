package org.introclass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rowtabcol {

    static WebDriver driver;

    public static void main(String[] args) {

        driver = new ChromeDriver();
        
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/r.php?entry_point=login");

       
        List<WebElement> tables = driver.findElements(By.tagName("table"));

        if (tables.size() > 0) {
        	
            System.out.println("Tables found: " + tables.size());

            List<WebElement> rows = tables.get(0).findElements(By.tagName("tr"));

            for (WebElement row : rows) {
            	
                List<WebElement> cols = row.findElements(By.tagName("td"));
                
                if (cols.size() > 1) {
                	
                    System.out.println(cols.get(1).getText());
                }
            }
        } else {
        	
            System.out.println("No tables found");
        }
      //text box count
     List<WebElement> tb = driver.findElements(By.xpath("//input[@type='text']"));
     
     System.out.println(tb.size());
     
   //button count
     
     List<WebElement> btns = driver. findElements(By.xpath("//button[@type='button']"));
     
     System.out.println(btns.size());
     
   //radio buttons count
     
     List<WebElement> radiosbuttons = driver.findElements(By.xpath("//input[@type='radio']")); 
     
     System.out.println(radiosbuttons.size());
     
     
     
   //dropdown count
     
     List<WebElement> dd = driver. findElements(By.tagName("select"));
     
     System.out.println(dd.size());
     
   //links count
     
     List<WebElement> links = driver.findElements(By.tagName("a"));
     
     
     System.out.println(links.size());
     
     
  // images count  
     
     List<WebElement> images = driver.findElements(By.tagName("img"));
     
     System.out.println(images.size());
     
  // product count  
     List<WebElement> productCount = driver. findElements(By.xpath("//input[@class='sdsd']"));
     
     System.out.println(productCount.size());
     
     
    }
}
