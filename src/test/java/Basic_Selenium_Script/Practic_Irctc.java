package Basic_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Practic_Irctc {
	

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			 ChromeOptions options = new ChromeOptions();
		        options.addArguments("--disable-notifications");
		        WebDriver driver = new ChromeDriver(options);
			//WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://www.irctc.co.in/nget/train-search");
			driver.findElement(By.xpath("//input[@class='ng-tns-c57-8 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted']")).sendKeys("Bksc", Keys.ARROW_DOWN, Keys.ENTER);
			
			driver.findElement(By.xpath("//input[@class='ng-tns-c57-9 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted']")).sendKeys("Rnc", Keys.ARROW_DOWN, Keys.ENTER);
			
			
			

		}

	}



