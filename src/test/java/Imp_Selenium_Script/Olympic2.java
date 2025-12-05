package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Olympic2 {
	@Test
	public void oly_Test() {
		WebDriver driver = new ChromeDriver();
         Actions action = new Actions(driver);
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
         driver.get("https://www.olympics.com/en/olympic-games/tokyo-2020");
         driver.findElement(By.id("onetrust-accept-btn-handler")).click();
         driver.findElement(By.linkText("Results")).click();
         action.scrollByAmount(0, 2000).perform();

         driver.findElement(By.xpath("//p[text()='Boxing']")).click();
         driver.findElement(By.xpath("//span[text()='Event']")).click();

       driver.findElement(By.xpath("//div[@class='sc-d0fd8f2b-3 oxuPj']")).click();
       driver.findElement(By.xpath("//p[text()='London 2012']")).click();
       driver.findElement(By.xpath("//button[@data-cy='discipline-select']")).click();
       driver.findElement(By.xpath("//p[text()='Boxing']")).click();
       driver.findElement(By.xpath("//div[@class='sc-d0fd8f2b-3 begcQS']")).click();
       driver.findElement(By.xpath("//div[@data-cy='inline-wizard-events']/descendant::p[text()='56kg men']")).click();
       driver.findElement(By.xpath("//span[text()='Go']")).click();

       
   
             
         
         

		
	}

}
