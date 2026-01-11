package dropDown2;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import sun.awt.SunHints.Value;

public class DropDown {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/");
		driver.manage().deleteAllCookies();
		
		//Get links size	
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total links- "+ links.size());
		
		//Get img size
		List<WebElement> img = driver.findElements(By.tagName("img"));
		System.out.println("Total links- "+ img.size());
		
		//Get header element (size of header)
		List<WebElement> h1 = driver.findElements(By.tagName("h1"));
		System.out.println("Total links- "+ h1.size());
		
	   //Get h1 text
		for(int i = 0; i< h1.size(); i++) {
		String text = h1.get(i).getText();
		System.out.println("Text- "+ text);
		
		//Get Link Text	
		for (int a = 0; a< links.size(); a++) {
		String text1 = links.get(a).getText();	
		System.out.println("Link Text- " + text1);
		
		//Get Link Attribute
		String hrefAttr = links.get(i).getAttribute("href");
		System.out.println("hrefAttr- " + hrefAttr);
		
		//Get aria-label of 
		String hrefAttr1 = links.get(i).getAttribute("aria-label");
		System.out.println("hrefAttr1- " + hrefAttr1);
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
		
		}

	}

}
