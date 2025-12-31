package org.introclass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Jss {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com");

		

		driver.manage () .window().maximize ();
		WebElement emailTxt = driver.findElement(By.id("email"));

	

		JavascriptExecutor js = (JavascriptExecutor) driver;


		js.executeScript ("arguments [0].setAttribute('style', 'background: RED ;border: 5px solid Black')", emailTxt);
}
}