package ValidatingError;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ValidatingErrorMessage {
	String expectedErrorMessage = "Enter an email or phone number";
	
	@Test
	public void lauchBrowser() {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver(); 
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	driver.get("https://gmail.com/");
	
	
	WebElement nextbutton = driver.findElement(By.id("identifierNext"));
	nextbutton.click();
	
	
	WebElement actualErrorMessage = driver.findElement
   (By.cssSelector("#view_container > div > div > div.pwWryf.bxPAYd > div > div.WEQkZc > div > form > span > section > div > div > div.d2CFce.cDSmF > div > div.LXRPh > div.dEOOab.RxsGPe > div"));
	actualErrorMessage.getText();
	System.out.println("actualErrorMessage" + actualErrorMessage);
	
	Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Error massage does not found.");
	
	driver.close();
	driver.quit();
	}
}
