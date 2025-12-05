package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class A_amazon_lang {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Actions a= new Actions(driver);
		a.moveToElement(driver.findElement(By.xpath("//span[@class=\"nav-line-2\"]/div"))).build().perform();
		driver.findElement(By.xpath("//div[@id=\"nav-flyout-icp\"]/descendant::div[@class=\"nav-template nav-flyout-content nav-tpl-itemList\"]/ul/li//span[@class=\"nav-text\"]/span[.='MR']/preceding-sibling::i")).click();

	}

}
