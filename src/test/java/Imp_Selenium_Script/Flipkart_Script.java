package Imp_Selenium_Script;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart_Script {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();		
	driver.get("https://flipkart.com/");
	driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("mobile", Keys.ENTER);
	System.out.println("done");
	List<WebElement> lists=driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
	for(WebElement list:lists) {
		String name = list.getText();
		System.out.print(name+" - ");
		System.out.println(list.findElement(By.xpath("//div[.='"+name+"']/../following-sibling::div//div[@class='Nx9bqj _4b5DiR']")).getText());
	}
			
	}
}
