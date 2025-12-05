package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class z_cardekho {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(opt);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cardekho.com/");
		WebElement dd = driver.findElement(By.xpath("//span[text() ='NEW CARS ']"));
		Actions a= new Actions(driver);
	    a.moveToElement(dd).perform();
	    driver.findElement(By.xpath("//a[@href='/newcars']")).click();
	    WebElement explore = driver.findElement(By.xpath("//a[@href='https://www.cardekho.com/best-suv']"));
		a.moveToElement(explore).perform();
		List<WebElement> name = driver.findElements(By.xpath("(//div[@class='gsc_ta_scroll  gsc_ta_scroll_move '])[2]/descendant::li"));
		int size =name.size();
		for(int i=0;i<size;i++) {
			name.get(i).click();
			String text=name.get(i).getText();
			System.out.println(text);
		}
		

		
	}
	
}
