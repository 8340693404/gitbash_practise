package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Bbc_Sport {

	@Test
	public void olympics() {
		String sportsDiscipline = "Badminton";
		String event = "Men's Singles";
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.manage().window().maximize();
		driver.get("https://www.bbc.com/sport/olympics/paris-2024/medals");
		driver.findElement(By.xpath("//span[text()='Medal results']")).click();
		
		Select sel=new Select(driver.findElement(By.id("discipline-selector")));
		sel.selectByVisibleText(sportsDiscipline);
		
		Select sel1=new Select(driver.findElement(By.id("event-selector")));
		sel1.selectByVisibleText(event);
		List<WebElement> countries = driver.findElements(By.xpath("//div[@class='ssrcss-7dafha-DesktopNames e1dg50ic3']/div[@class='ssrcss-1xzbuw5-SecondaryName e1dg50ic0']"));
		System.out.println("winning countries are:");
		int c = 1;
		for(WebElement country: countries) {
			
			System.out.println(c+++" : "+country.getText());
		}
	}



	}


