package Basic_Selenium_Script;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class paginationProductList {

	@Test
	public void pagination_Automation()
	{
		//Scanner s=new Scanner(System.in);
		//System.out.println("Enter the Name");
		//String name=s.next();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");	
		driver.manage().window().maximize();
		WebElement page=driver.findElement(By.xpath("//ul[@id=\"pagination\"]"));
		Actions action=new Actions(driver);
		action.scrollToElement(page).build().perform();
		List<WebElement> Pagination=driver.findElements(By.xpath("//ul[@id=\"pagination\"]/child::li"));
		
		for (int i = 1; i <=Pagination.size(); i++) {
			
              
				List<WebElement> name=driver.findElements(By.xpath("//table[@id='productTable']/child::tbody/tr/td[2]"));
				List<WebElement> id=driver.findElements(By.xpath("//table[@id='productTable']/child::tbody/tr/td[1]"));
				
				for(int j=0 ;j<id.size() ;j++) {
					System.out.println(id.get(j).getText() + " : " + name.get(j).getText());
				}
				
				Pagination.get(i).click();
            }
			
		}
		
	}

