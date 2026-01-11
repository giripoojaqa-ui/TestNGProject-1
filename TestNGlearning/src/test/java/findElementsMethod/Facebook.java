package findElementsMethod;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Facebook {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/");
		driver.manage().deleteAllCookies();
		
		//Get total size
		List<WebElement> value = driver.findElements(By.id("option"));
		System.out.println("Total size are- "+ value.size());
		
		//Get Links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total links are- "+ links.size());
				
	
		
		//Link Attribute
		//String hrefAttr = value.get(i).getAttribute("href");
	//	System.out.println("total hrefAttr- " + hrefAttr);
				
		
		

	}

}
