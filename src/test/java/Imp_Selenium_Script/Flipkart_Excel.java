package Imp_Selenium_Script;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Flipkart_Excel {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://flipkart.com/");
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("mobile", Keys.ENTER);
	    System.out.println("done");
	    driver.findElement(By.xpath("//div[text()='Google']")).click();
	    Thread.sleep(Duration.ofSeconds(2));
	    int page=2;
	    for(;;) {
	    	try {
	    		
	   List<WebElement>googlemobile=driver.findElements(By.xpath("//div[@class='KzDlHZ' and contasins (.,'(Refurbished) Google Pixel 8 (Hazel, 256 GB)')]"));
	   
	   for(WebElement list:googlemobile) {
			String name = list.getText();

			System.out.print(name+" - ");
			System.out.println(list.findElement(By.xpath("//div[.='"+name+"']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']")).getText());
	}
	   break;
	    	}
	    	catch(Exception e) {
	    		 List<WebElement>googlemobile1=driver.findElements(By.xpath("//div[@class='KzDlHZ' and contains (.,'Google')]"));
	    		   
	    		   for(WebElement list1:googlemobile1) {
	    				String name1 = list1.getText();

	    				System.out.print(name1+" - ");
	    				System.out.println(list1.findElement(By.xpath("//div[.='"+name1+"']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']")).getText());
	    		}
    
	    		driver.findElement(By.xpath("//nav[@class='WSL9JP']//a[@text='"+page+"']")).click();
	    		page++;
	    
	    

	}

	}
	}
}

