package ValidatingError;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleAlert2 {
	
	@Test
  public void lauchBrowser() {
	  WebDriverManager.chromedriver().setup();
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://formy-project.herokuapp.com/modal");
	  
	  WebElement nextbutton = driver.findElement(By.id("modal-button"));
	  nextbutton.click();
	  
	  
	  
	 /// Alert alert  =(ExpectedConditions.alertIsPresent());
	  
	  
  }
	
	
	


}

