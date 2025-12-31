package org.introclass;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileHandling {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");

		WebElement fileUploadInput = driver.findElement(By.id("file-upload"));

		File fileToUpload = new File(
                "C:\\Users\\santh\\eclipse-workspace1\\IntroSele\\txt\\Xpath.txt");

        String absolutePath = fileToUpload.getAbsolutePath();
        System.out.println("Uploading file from: " + absolutePath);

        fileUploadInput.sendKeys(absolutePath);

        
        WebElement submitButton = driver.findElement(By.id("file-submit"));
        submitButton.click();
    }
}