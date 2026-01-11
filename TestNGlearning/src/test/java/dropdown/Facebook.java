package dropdown;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;
import sun.awt.SunHints.Value;

public class Facebook {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.facebook.com/");
		
		WebElement month = driver.findElement(By.id("month"));
		Select selectobj = new Select(month);
		selectobj.selectByValue("1");
		
		WebElement day = driver.findElement(By.id("day"));
		Select selectobj1 = new Select(day);
		selectobj1.selectByValue("1");
		
		WebElement year = driver.findElement(By.id("year"));
        Select selectobj2 = new Select(year);
        selectobj2.selectByValue("2020");
        
        //Get Links
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links are- " + links.size());
        
        // loop using arrayList	
        for(int i = 0; i<links.size(); i++) {
        String linkText = links.get(i).getText();
        System.out.println("Links- " + linkText);
        
        //Link Attribute
        String hrefAttri = links.get(i).getAttribute("href");
        System.out.println("hrefAttri- "+ hrefAttri);
        	
        }
        
        
        
        
        
        
	}

}
