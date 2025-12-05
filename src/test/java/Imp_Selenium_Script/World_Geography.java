package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class World_Geography {
	@Test
	public void Country() {
		WebDriver driver=new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions action = new Actions(driver);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.worldometers.info/geography/countries-of-the-world/");	
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//p[text()='More']")).click();
		driver.findElement(By.xpath("//a[text()='Food & Agriculture']")).click();
		driver.findElement(By.xpath("//h2[@id='country-food--agriculture-profiles']/../descendant::a[text()='India']")).click();
		String text=driver.findElement(By.xpath("//div[.=' How many are undernourished? ']/../descendant::strong[@class='text-2xl']")).getText();
		System.out.println(text);
		
	        
		}

}
