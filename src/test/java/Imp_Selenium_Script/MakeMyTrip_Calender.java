package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MakeMyTrip_Calender {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
	 	WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 	driver.manage().window().maximize();
	 	driver.get("https://www.makemytrip.com/flights/");
	 	driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
	 	driver.findElement(By.xpath("//span[text()='Departure']")).click();
	 	driver.findElement(By.xpath("//div[text()='June 2025']/parent::div/following-sibling::div[@class='DayPicker-Body']/descendant::p[text()='20']")).click();
	 	System.out.println("done");
	 	driver.quit();
	 	
	 	


	}

}
