package com.test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGbasic {
	
	@BeforeSuite
	public void setUp() {
	System.out.println("setup system property for chrome");	
}
	
	@BeforeClass
	public void launchBrowser() {
	System.out.println("chrome browser launch");

}
	@BeforeMethod
	public void enterURL() {
		System.out.println("enter URL");	
		
	}
	@BeforeTest()
	public void login() {
	System.out.println("login method");		
	}
	@Test
	public void googleTitleTest() {
	System.out.println("Google Title Test");	
	}
	
	@AfterMethod
	public void logout() {
	System.out.println("logout method");	
	}
	
	
	
	
	
	
}
