package org.introclass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Jsexecutioner {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		
		WebElement email =   driver.findElement(By.id("email"));
		WebElement pass =   driver.findElement(By.id("pass"));
		WebElement button =   driver.findElement(By.xpath("//button[@data-testid='royal-login-button']"));
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','santhosh')",email);
		js.executeScript("arguments[0].setAttribute('value','1234567)",pass);
		js.executeScript("arguments[0].click()",button);
		
		
	}
	
}
