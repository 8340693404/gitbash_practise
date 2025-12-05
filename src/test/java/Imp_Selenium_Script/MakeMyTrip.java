package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MakeMyTrip {

	@Test
	
	public void Make1() throws Throwable {
		
		// ChromeOptions options = new ChromeOptions();

	
	      //  options.addArguments("--disable-notifications");

	        //WebDriver driver = new ChromeDriver(options);
		
		WebDriver driver = new ChromeDriver();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();

		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]")).click();
		driver.findElement(By.xpath("//span[text()='Cruise']")).click();
    	driver.findElement(By.xpath("//span[@class='appendBottom5 field-label blue-font ']/../input[@id='destinationCity']")).click();
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Destination\"]")).sendKeys("india");
		driver.findElement(By.xpath("//b[text()='India']")).click();
		
		
		
	
		
		
		
		System.out.println("done");
        

	}

}
