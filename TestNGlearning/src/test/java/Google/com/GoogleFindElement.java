package Google.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleFindElement {
	
	public static void main(String[] args) {

	  WebDriverManager.chromedriver().setup();
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.google.com/");
	  
	  System.out.println(driver.findElement(By.name("btnK")).isDisplayed());
	  
	  
	  WebDriverManager.chromedriver().setup();
	  WebDriver Cdriver = new ChromeDriver();
	  
	  
}
}
