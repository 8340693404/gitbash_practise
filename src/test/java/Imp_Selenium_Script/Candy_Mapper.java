package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Candy_Mapper {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://candymapper.com/");
		driver.findElement(By.id("popup-widget307423-close-icon")).click();
		Actions action=new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,2900)");
     
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@data-aid='First Name']")).sendKeys("yuvi");
     
        driver.findElement(By.xpath("//input[@data-aid='Last Name']")).sendKeys("virat");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@data-aid='CONTACT_FORM_EMAIL']")).sendKeys("abc123@gmail.com");
       
        driver.findElement(By.xpath("//textarea[@placeholder='Message']")).sendKeys("hi how are you");
       driver.findElement(By.xpath("//button[@type='submit']")).click();
        System.out.println("done");
       // driver.quit();
		

	}

}
