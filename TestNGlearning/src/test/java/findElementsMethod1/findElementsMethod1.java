package findElementsMethod1;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class findElementsMethod1 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/");
		driver.manage().deleteAllCookies();
		
	    
		WebElement day = driver.findElement(By.id("day"));
		Select select = new Select(day);
		List<WebElement> listsDays = select.getOptions();
		System.out.println("Total days are- "+ listsDays.size());
		 
		WebElement month = driver.findElement(By.id("month")); 
		Select select1 = new Select(month);
		List<WebElement> listsmonths = select1.getOptions();
		System.out.println("Total months are-" + listsmonths.size());
		
		WebElement year = driver.findElement(By.id("year"));
		Select select2 = new Select(year);
		List<WebElement> listsyear = select2.getOptions();
		System.out.println("Total years are-" + listsyear.size());
		
		//find the 
	
		
		
	}

}
