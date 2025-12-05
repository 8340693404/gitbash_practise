package Imp_Selenium_Script;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prac_AutoSugg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.flipkart.com/");
        //driver.findElement(By.name("q")).sendKeys("mobile"+Keys.ENTER);
        //driver.findElement(By.xpath("//div[text()='Google']")).click();
		//List<WebElement>list=driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
	
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("selenium");
		List<WebElement>list=driver.findElements(By.xpath("//div[@class='lnnVSe']"));
		
		
		System.out.println(list.size());
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i).getText());
		}
		
		

	}

}
