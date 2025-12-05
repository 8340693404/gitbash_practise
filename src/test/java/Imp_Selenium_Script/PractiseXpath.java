package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PractiseXpath {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 	driver.manage().window().maximize();
	 	driver.get("https://rpachallenge.com/");
	 	driver.findElement(By.xpath("//input[@ng-reflect-name='labelFirstName']")).sendKeys("yuvi");

	}

}
