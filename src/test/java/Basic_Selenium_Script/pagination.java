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

public class pagination {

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
		
		for(int i=0;i<=Pagination.size();i++)
		{
			try
			{
              driver.findElement(By.xpath("//table[@id='productTable']/child::tbody/tr[contains(.,'Soundbar')]/td[4]/input")).click();
				String price = driver.findElement(By.xpath("//table[@id='productTable']/child::tbody/tr[contains(.,'Soundbar')]/td[3]")).getText();
				List<WebElement> name=driver.findElements(By.xpath("//table[@id='productTable']/child::tbody/tr/td[2]"));
				for(WebElement e: name) {
					System.out.println(e.getText());
				}
			System.out.println(price);
			break;
		}
			catch(Exception e)
            {
				Pagination.get(i).click();
            }
			
		}
		
		//driver.quit();
		
	}



}
