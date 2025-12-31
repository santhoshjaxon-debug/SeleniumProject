package org.introclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Intro2 {
    public static void main(String[] args) {
        WebDriver drv = new ChromeDriver();
        drv.get("https://www.facebook.com/");

        WebElement email = drv.findElement(By.id("email"));
        email.sendKeys("9176585040");

        WebElement pass = drv.findElement(By.id("pass"));
        pass.sendKeys("9176585040");

        WebElement loginBtn = drv.findElement(By.id("login"));

        drv.get("file:///C:/example/notclickable.html");

        WebElement btn = drv.findElement(By.id("realBtn"));

    }
}
