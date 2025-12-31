package org.introclass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeOptionsDemo {

    public static void main(String[] args) {

        // Create Selenium ChromeOptions object
        ChromeOptions options = new ChromeOptions();

        // Add arguments
        options.addArguments("--start-maximized");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--headless=new");  // enable only if needed
        options.addArguments("--incognito");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--ignore-certificate-errors");

 
        ChromeDriver driver = new ChromeDriver(options);

        driver.get("https://www.redbus.in/");
    }
}
