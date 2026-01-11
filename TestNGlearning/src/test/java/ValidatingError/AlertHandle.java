package ValidatingError;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertHandle {

String expectedAlertMessage = "Some text here";
	
	@Test
	public void lauchBrowser() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver(); 
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	driver.get("https://formy-project.herokuapp.com/modal");
	
	WebElement nextbutton = driver.findElement(By.id("modal-button"));
	nextbutton.click();
	WebDriverWait wait = new WebDriverWait(driver, 10);
	Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	alert.getText();
	System.out.println(alert);	
	alert.accept();
	
	
	//Handling alertbox
	//Alert alert = driver.switchTo().alert();
	//String actualAlertmessage = driver.switchTo().alert().getText();
	//compare text now
	//Assert.assertEquals(actualAlertmessage, expectedAlertMessage, "AlertMessage");
	
	//alert.accept();
	
//	driver.close();
}
}
