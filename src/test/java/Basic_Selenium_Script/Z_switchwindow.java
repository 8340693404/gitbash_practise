package Basic_Selenium_Script;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Z_switchwindow {

	@Test
	public void test() {
		
	
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		String pw=driver.getWindowHandle();
		driver.findElement(By.xpath("//a[text()='Shopsy']")).click();
		Set<String> cw =driver.getWindowHandles();
		for(String window:cw) {
			driver.switchTo().window(window);
			System.out.println(driver.getTitle());
			if(driver.getTitle().contains("Shopsy"))
			{
				driver.findElement(By.xpath("//input[@type='text']")).sendKeys("mobiles");
			}
		}
		driver.switchTo().window(pw);
		

	}
	
	@Test
	 public void Window() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/windows");
		String pw=driver.getWindowHandle();
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		Set<String>allWid=driver.getWindowHandles();
		for(String id:allWid) {
			if(!id.equals(pw)) {
				driver.switchTo().window(id);
				break;
			}
		}
		String currUrl=driver.getCurrentUrl();
		System.out.println(currUrl);
		driver.switchTo().window(pw);
		String actUrl=driver.getCurrentUrl();
		System.out.println(actUrl);
}
	
	
	@Test
	public void Sel() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.google.com/");
	  driver.findElement(By.name("q")).sendKeys("selenium");
	  List<WebElement>total=driver.findElements(By.xpath("//div[@class=\"OBMEnb\"]/descendant::li"));
	  System.out.println(total.size());
	  for(WebElement s1:total) {
		  String text = s1.getText();
          System.out.println(text);
          if (text.equalsIgnoreCase("selenium")) 
              System.out.println("done");
         
          
      }

      driver.quit();
  }

}

