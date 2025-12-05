package Imp_Selenium_Script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Z_Copy_Pass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("url");	
		driver.manage().window().maximize();
		WebElement login=driver.findElement(By.id("login"));   //locate  user textbox and enter text
		login.sendKeys("mithun");
		login.sendKeys(Keys.chord(Keys.CONTROL,"a"));          //select all====a)
		login.sendKeys(Keys.chord(Keys.CONTROL,"c"));          //copy all===c
		WebElement pass=driver.findElement(By.id("password"));   //locate password textbox
		pass.sendKeys(Keys.chord(Keys.CONTROL,"v"));            // paste the password===v
		
		
		
		    
		
	}

}
