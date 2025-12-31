package org.introclass;
import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class LocateusingText {
	
	 public static void main(String[] args) throws Exception {

	      WebDriver driver= new ChromeDriver();
	      driver.get("https://www.youtube.com/");
	      
	      driver.manage().window().maximize();
	      
	      
	      TakesScreenshot ts = (TakesScreenshot) driver; 
	        File temp = ts.getScreenshotAs(OutputType.FILE);
	        File target = new File("C:\\Users\\santh\\OneDrive\\Pictures\\youtube_home.png");

	        
	        FileUtils.copyFile(temp, target);
	    }
}
