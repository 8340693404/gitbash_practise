package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Amanapuranloan {
	@Test
	public void Gold_Test() {
		WebDriver driver = new ChromeDriver();
		
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
         driver.get("https://www.manappuram.com/");

         WebElement gold = driver.findElement(By.xpath("//a[text()='Gold Loan Calculator']"));
     	
     	Actions actions = new Actions(driver);
     	actions.scrollToElement(gold).build().perform();
     	gold.click();
         driver.findElement(By.name("username")).sendKeys("mithun");
         driver.findElement(By.name("phone_number")).sendKeys("9870654321");
         driver.findElement(By.name("email")).sendKeys("abc123@gmail.com");
        driver.findElement(By.name("city")).sendKeys("Btm");
        driver.findElement(By.id("edit-gold-weight")).sendKeys("200");
        driver.findElement(By.xpath("//span[text()='State']")).click();
        driver.findElement(By.xpath("//input[@class='select2-search__field']")).sendKeys("Assam");
		driver.findElement(By.xpath("//span[text()='Gold Type']")).click();
		driver.findElement(By.xpath("//input[@class='select2-search__field']")).sendKeys("Solid");
		driver.findElement(By.xpath("//button[text()='Calculate']")).click();
		System.out.println("done");
         

         
         
         
	}
}