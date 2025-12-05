package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Omio_Script {
	public static void main(String []args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://www.omio.com/");	
	 // enter text in from textfield
		WebElement nn=driver.findElement(By.xpath("//input[@data-id='departurePosition']"));
         //nn.clear();
         //nn.sendKeys("Madrid Chamartín");
         Thread.sleep(1000);
         List<WebElement> list = driver.findElements(By.xpath("//div[@class='_ef203']//p"));
         for(WebElement w : list) {
        	 System.out.println(w.getText());
         }
        	    
	    //  
//	   WebElement mm=driver.findElement(By.xpath("//input[@data-id='arrivalPosition']"));
//	   mm.clear();
//	   Thread.sleep(2000);
//      mm.sendKeys("Barcelona Sants, Spain"+Keys.ENTER);
//
//       driver.findElement(By.id("buttonDepartureDate")).click();
//
//      driver.findElement(By.xpath("//li[@class='_f188f _ee67a']/ancestor::div[@class='_a0d9b' and contains(.,'July')]/descendant::span[text()=\"18\"]")).click();
//       driver.findElement(By.xpath("//span[text()='No discount card']")).click();
//
//        driver.findElement(By.xpath("(//button[@type=\"button\" and @class=\"sc-x3fcy-0 eBUOzV\"])[position()=1]")).click();
//     driver.findElement(By.xpath("//span[text()='Search']")).click();
//      System.out.println("done");
       
	}

}
