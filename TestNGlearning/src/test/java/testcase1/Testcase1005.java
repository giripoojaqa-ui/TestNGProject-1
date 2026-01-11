package testcase1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Testcase1005 {
	
	@BeforeSuite
	public void setUp() {
		System.out.println("This method use to setup webdriver.");
	}
	
	@BeforeClass
	public void launchBrowser() {
		System.out.println("This method use to launch the Browser.");
	}

	@BeforeMethod
	public void enterUrl() {
		System.out.println("This method use to enter the Url.");
	}
	
	@BeforeTest
	public void logIn() {
		System.out.println("This method use to login the web.");
	}
	
	@Test(priority = 1)
	public void goggleTitleTest() {
		System.out.println("This method use to test google title1. ");
	}
	@Test(priority = 2)
	public void goggleTitleTest2() {
		System.out.println("This method use to test facebook title2. ");
	}
	
	@AfterMethod
	public void logOut() {
		System.out.println("This method use to Logout.");
	}
	
	@AfterTest
	public void deleteAllCookies() {
		System.out.println("This method use to delete all cookies.");
	}
	
	@AfterClass
	public void closeBrowser() {
		System.out.println("This method use to close the browser.");
	}
	
	@AfterSuite
	public void denerateTestReport() {
		System.out.println("This method use to denerate test report.");
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
