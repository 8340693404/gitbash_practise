package Imp_Selenium_Script;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class z_flipkart {

@Test
public void flipkart() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		WebElement dd = driver.findElement(By.xpath("//img[@alt=\"Fashion\"]"));
		Actions a= new Actions(driver);
	    a.moveToElement(dd).click().perform();
	    driver.findElement(By.xpath("//a[text()=\"Men's T-Shirts\"]")).click();
	    driver.findElement(By.xpath("//div[@class=\"_75nlfW\"]/div[@data-id=\"TSHHEZNVTFH7AY7R\"]")).click();
	    Set<String>win=driver.getWindowHandles();
	    for(String window:win) {
	    	driver.switchTo().window(window);
	    	String url=driver.getCurrentUrl();
	    	if(url.contains("TSHHEZNVTFH7AY7R")) {
	    		break;
	    	}
	    }
	    driver.findElement(By.xpath(" //*[name()='svg' and @class='NwyjNT']")).click();
	    String price=driver.findElement(By.xpath("//span[text()='498']")).getText();
	    String rep=price.replace("₹","");
	   int p= Integer.parseInt(rep);
	   int p1=p*2;
	    //System.out.println(price);
	    driver.findElement(By.xpath("//button[text()='+']")).click();
	    String price1=driver.findElement(By.xpath("//span[text()='996']")).getText();
	    String rep1=price1.replace("₹","");
	    
		   int p2= Integer.parseInt(rep1);
		   System.out.println(p+"  "+p1+"   "+p2);
		   Assert.assertEquals(p1, p2);
		   
	   
	    driver.quit();
	    
	    
	    
	    
		
		


	}

}
