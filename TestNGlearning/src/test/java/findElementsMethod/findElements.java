package findElementsMethod;


import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class findElements {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.wikipedia.org/");
		driver.manage().deleteAllCookies();
		
		//explict wait
		//create object of WebDriverWait
		// Add your expected condition
			
		//WebDriverWait wait = new WebDriverWait(driver,10);
		//wait.until(ExpectedConditions.))
		
		//Get total size
		List<WebElement> value = driver.findElements(By.tagName("option"));
		System.out.println("Total size are- "+ value.size());
		
		//Looping all list of value
		//Get total text
		for (int i=0; i<value.size(); i++) {
			
		String text = value.get(i).getText();
		System.out.println("Text- "+ text);
		
		//Get Attribute
		String valueAttr = value.get(i).getAttribute("value");
		System.out.println("valueAttr- "+ valueAttr);
		
		String languageAttr = value.get(i).getAttribute("lang");
		System.out.println("languageAttr- "+ languageAttr);
		
		//Get Links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total links are- "+ links.size());
		
		//Get Link Attribute
		String hrefAttr = value.get(i).getAttribute("href");
		System.out.println("hrefAttr- "+ hrefAttr);
		
		// click on each link.
		links.get(i).click();
		
		//Navigate back to previous page.
		driver.navigate().back();
		
		
		
	//	driver.close();
			
}
}
}
