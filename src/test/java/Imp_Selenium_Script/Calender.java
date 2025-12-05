package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 	driver.manage().window().maximize();
	 	driver.get("https://www.redbus.in/");
	 	driver.findElement(By.xpath("//i[@class='icon___0039d4 icon icon-date_range']")).click();
	 	
	 	driver.findElement(By.xpath("//span[text()='16 Jun, 2025']"));
	 	System.out.println("done");
	 	driver.quit();
	 	

	}

}
