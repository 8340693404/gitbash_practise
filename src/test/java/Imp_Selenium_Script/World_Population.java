package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class World_Population {
	@Test
	public void sampleTest()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.worldometers.info/world-population/");	
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
         js.executeScript("window.scrollBy(0,9000)");
         String country = "Chile";

         for (int i = 1; i <= 24; i++) {
             try {
                 if (driver.findElement(By.xpath("//a[text()='" + country + "']")).isDisplayed()) {
                     String worldshare = driver.findElement(By.xpath("//a[text()='" + country + "']/../../td[4]")).getText();
                     System.out.println("The Country is:" + country + " worldshare is: " + worldshare);
                     break; 
                 }
             } catch (Exception e) {
                 
             }

             
             if (i < 24) 
             {
                 int page = i + 1;
                 try {
                     driver.findElement(By.xpath("//button[@data-page='" + page + "']")).click();
                     Thread.sleep(1000); 
                 } catch (Exception e) {
                     System.out.println("Unable to click page button: " + page);
                }
             }
         }

         driver.quit();
     }
 }
	


