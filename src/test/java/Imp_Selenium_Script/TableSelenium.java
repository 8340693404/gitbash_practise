package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableSelenium {

	public static void main(String[] args) {
		String ExpectedName="VR Headset";
		WebDriver driver= new ChromeDriver();
	 	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 	driver.manage().window().maximize();
	 	driver.get("https://testautomationpractice.blogspot.com/");
	 	boolean flag = true;
	 	for(int i=1; ; i++) {
 			try {
 				driver.findElement(By.xpath("//a[text()='"+i+"']")).click();

 			} catch (Exception e) {
 				System.out.println("product not present in table");
 				break;
 			}
 			WebElement table = driver.findElement(By.id("productTable"));
 			List<WebElement> datas = table.findElements(By.tagName("td"));
 			


	}

	}
}
