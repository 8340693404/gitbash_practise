package Imp_Selenium_Script;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;



public class New_Makemytrip {

	

	@Test
	public void cruseTest() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		driver.get("https://www.makemytrip.com");
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		driver.findElement(By.xpath("//span[@class='chNavIcon appendBottom2 chSprite chCruise inactive']")).click();
		
		driver.findElement(By.xpath("//span[@class='appendBottom5 field-label  ']/../input")).click();
		driver.findElement(By.xpath("//input[@placeholder='Enter Destination']")).sendKeys("India");
		driver.findElement(By.xpath("//p[.='India']")).click();
		 
		WebElement dest = driver.findElement(By.xpath("//input[@placeholder='Select Month']"));
		Thread.sleep(2000);
		dest.click();
		driver.switchTo().activeElement();
		driver.findElement(By.xpath("//div[.='Aug']")).click();
		driver.findElement(By.xpath("//button[@class='primaryBtn font16 latoBlack ApplyBtn lineHeight29']")).click();
		driver.findElement(By.xpath("//button[@class='primaryBtn font24 latoBlack widgetSearchBtn lineHeight29']")).click();
		//Thread.sleep(1000);
		Set<String>tabs=driver.getWindowHandles();
		String id=driver.getWindowHandle();
		for(String tab:tabs) {
			driver.switchTo().window(tab);
			String url=driver.getCurrentUrl();
			String acturl="https://mmt.odysol.com/swift/cruise";
			if(url.contains(acturl)) {
				break;
			}
		}
		
	WebElement x1=	driver.findElement(By.xpath("(//span[@class=\"cruise-price text-price-color custom-top-margin\"]/descendant::span[@class='cruise-low-price'])[position()=1]"));
	System.out.println(x1.getText());
	WebElement x2=	driver.findElement(By.xpath("(//span[@class=\"cruise-low-price\"])[position()=1]"));
	System.out.println(x2.getText());
		
	//WebElement x3=	driver.findElement(By.xpath("(//div[@data-ody-id=\"CruisePricesDetails\"]/descendant::span[@class=\"cruise-low-price\"])[position()=1]\r\n"
			//+ "\r\n"
			//+ ""));
	//System.out.println(x3.getText());
		
	WebElement x4=	driver.findElement(By.xpath("(//span[text()='₹12,936'])[position()=1]"));
	System.out.println(x4.getText());
	WebElement x5=	driver.findElement(By.xpath("(//span[@class=\"cruise-low-price\" and ancestor::div[@data-ody-id=\"CruisePricesDetails\"]])[position()=1]"));
	System.out.println(x5.getText());
	WebElement x6=	driver.findElement(By.xpath("(//div[contains(@data-ody-id, \"CruisePricesDetails\")]//span[contains(@class, \"cruise-low-price\")])[position()=1]"));
	System.out.println(x6.getText());
		
		
		
		System.out.println("done");
		
      
	}
	}

