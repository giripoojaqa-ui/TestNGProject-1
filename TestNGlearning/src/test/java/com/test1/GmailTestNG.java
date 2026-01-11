package com.test1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GmailTestNG {
	WebDriver driver;
	
	@BeforeMethod
	public void lauchBrowser() {
	driver = new ChromeDriver();
	WebDriverManager.chromedriver().setup();
    driver.manage().window().maximize();//this line will maximize the browser.
	driver.get("https://gmail.com/");
	System.out.println("Lauching Browser");
		
	}
	
	@Test
	public void googleTitleTest() {
		
//	String actualTitle = driver.getTitle();
	String expectedTitle = "gmail.com";
	String actualTitle = driver.getTitle();
	Assert.assertEquals(actualTitle, expectedTitle, "Title doesnot match");
	
	
	
	System.out.println("Google Title Test"+ actualTitle);	
		System.out.println("Google Title Test");
	}
	
	@AfterMethod
	public void tearDown() {
	System.out.println("closing browser");	
	
	}
	
	
	
	

}
