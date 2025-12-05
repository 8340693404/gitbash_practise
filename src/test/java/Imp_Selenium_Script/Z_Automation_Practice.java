package Imp_Selenium_Script;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Z_Automation_Practice {
	@Test
	public void sampleTest()
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Name");
		String name=s.next();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");	
		driver.manage().window().maximize();
		WebElement page=driver.findElement(By.xpath("//ul[@id='pagination']"));
		Actions action=new Actions(driver);
		action.scrollToElement(page).build().perform();
		List<WebElement> Pagination=driver.findElements(By.xpath("//ul[@id='pagination']/child::li"));
		
		
		for(int i=0;i<=Pagination.size()-1;i++)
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
				Pagination.get(i).click();
            }
			
		}
		
		driver.quit();
		
	}
	
	@Test
	public void sampleTest_1()
	{
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");	
		driver.manage().window().maximize();
		String pw=driver.getWindowHandle();
		driver.findElement(By.xpath("//button[text()='New Tab']")).click();
		Set<String>allWid=driver.getWindowHandles();
		for(String id:allWid) {
			if(!id.equals(pw)) {
				driver.switchTo().window(id);
				break;
			}
		}
		//String currUrl=driver.getCurrentUrl();
		//System.out.println(currUrl);
		driver.switchTo().window(pw);
		//String actUrl=driver.getCurrentUrl();
		//System.out.println(actUrl);
}
		
	@Test
	public void sampleTest_2()
	{
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");	
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@id=\"confirmBtn\"]")).click();
		driver.switchTo().alert().accept();
		System.out.println("done");
	

	}
	@Test
	public void Upload()
	{
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");	
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1500)");
		File file=new File("./data/dog1.jpg");
		String absolutepath=file.getAbsolutePath();
		driver.findElement(By.id("singleFileInput")).sendKeys(absolutepath);
		
	}
	
	@Test
	public void Upload_Multiple()
	{
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");	
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		File file1=new File("./data/dog1.jpg");
		File file2=new File("./data/apple.jpg");
		
		String absolutepath1=file1.getAbsolutePath();
		String absolutepath2=file2.getAbsolutePath();
		String multiple=absolutepath1 + "\n" +absolutepath2;
		driver.findElement(By.id("multipleFilesInput")).sendKeys(multiple);
		
		
}
}





