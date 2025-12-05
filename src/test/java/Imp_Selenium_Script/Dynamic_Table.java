package Imp_Selenium_Script;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Dynamic_Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Name");
		String name=s.next();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1st select the total page
		
		 WebElement totalpage=driver.findElement(By.xpath("//ul[@id='pagination']"));
		 Actions action=new Actions(driver);
			action.scrollToElement(totalpage).build().perform();
			
			//select 1st page
			
			List<WebElement>page=driver.findElements(By.xpath("//ul[@id='pagination']/descendant::li"));
			
			for(int i=0;i<=page.size()-1;i++)
			{
				try
				{
					
				
					
					driver.findElement(By.xpath("//table[@id='productTable']/child::tbody/tr[contains(.,'"+name+"')]/td[4]/input")).click();
					String price = driver.findElement(By.xpath("//table[@id='productTable']/child::tbody/tr[contains(.,'"+name+"')]/td[3]")).getText();
					
					System.out.println(price);
					break;
				}
					catch(Exception e)
		            {
						page.get(i).click();
		            }
					
				}
				
				driver.quit();
				
			}

		

	}

