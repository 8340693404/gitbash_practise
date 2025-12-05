package Imp_Selenium_Script;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_Link {
	public static void main(String[] args) { 
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
 	driver.manage().window().maximize();
 	//driver.get("https://onlinesbi.sbi/");
 	driver.get("https://www.epfindia.gov.in/site_en/index.php");
 	List<WebElement>allLinks=driver.findElements(By.xpath("//a"));
 	System.out.println(allLinks.size());
 	for(WebElement link:allLinks) {
 		String eachlink=link.getAttribute("href");
 		try {
 			URL url= new URL(eachlink);
 			HttpURLConnection httpconn=(HttpURLConnection)url.openConnection();
 			int statusCode=httpconn.getResponseCode();
 			if(statusCode>=400) {
 				System.out.println(eachlink+"----"+statusCode);
 			}
 			}
 		catch(Exception e) {
 			
 		}
 	}
 	driver.quit();
 	
 	

}
}
