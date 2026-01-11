package dropdown;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dropDown {

	
public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://www.wikipedia.org/");
        
     //   driver.findElement(By.id("searchLanguage")).sendKeys(keysToSend);
       WebElement dropdown = driver.findElement(By.id("searchLanguage"));
       Select selectobj = new Select(dropdown);
   //   selectobj.selectByVisibleText("English");
       selectobj.selectByValue("it got");
       
        
        
        

        
}
}