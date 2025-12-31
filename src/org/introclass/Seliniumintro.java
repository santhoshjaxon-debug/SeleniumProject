package org.introclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;




public class Seliniumintro{ 
public static void main(String[] args) throws  InterruptedException{
	
	WebDriver D = new ChromeDriver();
	
	D.get("https://adactinhotelapp.com/");
	D.manage().window().maximize();
	WebElement Reg =D.findElement(By.xpath("//a[text()='New User Register Here']"));
	Reg.click();
	
	WebElement user =D.findElement(By.id("username"));
	user.sendKeys("santhoshjaxoN");
	
	WebElement Pass =D.findElement(By.id("password"));
	Pass.sendKeys("hexa12234@123");
	
	WebElement Pass2 =D.findElement(By.id("re_password"));
	Pass2.sendKeys("hexa12234@123");
	
	
	WebElement fname =D.findElement(By.id("full_name"));
	fname.sendKeys("santhoshg");
	
	WebElement eid =D.findElement(By.id("email_add"));
	eid.sendKeys("santhosh.jaxon@gmail.com");
	eid.click();
	
	Thread.sleep(10000);
	
	WebElement tick =D.findElement(By.id("tnc_box"));
	tick.click();
	
	WebElement finalsub =D.findElement(By.id("Submit"));
	finalsub.click();
	
	
	
	
	
	
}
	
}
