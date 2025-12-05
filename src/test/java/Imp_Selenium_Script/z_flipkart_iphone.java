package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class z_flipkart_iphone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphones"+Keys.ENTER);
		String text=driver.findElement(By.xpath("//span[@class=\"BUOuZu\"]")).getText();//Showing 1 – 24 of 675 results for "
		String no=text.replaceAll(".*of (\\d+) results.*","$1"); //675
		
		int total =Integer.parseInt(no);
		System.out.println(total);
		
		

	}

}
