package Imp_Selenium_Script;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
public class Amanyavar{
	@Test
	public void Clothe_Test() {
		
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://www.manyavar.com/");
driver.findElement(By.xpath("//button[text()='Agree & Close']")).click();
Actions actions = new Actions(driver);
driver.findElement(By.xpath("//p[text()='Men']")).click();
actions.scrollToElement(driver.findElement(By.xpath("//div[@class='col-12']//div[@class='category-block hidden-sm-down']//a[text()='KURTA JACKET SET']"))).build().perform();
driver.findElement(By.xpath("//div[@class='col-12']//div[@class='category-block hidden-sm-down']//a[text()='KURTA JACKET SET']")).click();
driver.findElement(By.xpath("//div[@class='product-details']//a[text()='Indigo Blue Ikat Inspired Kurta Jacket Set']")).click();
driver.findElement(By.xpath("//h1[text()='Indigo Blue Ikat Inspired Kurta Jacket Set']/ancestor::div[@class='col-12 col-lg-4']/descendant::div[@class='wishlist-add-to-cart first-add-to-cart-section js-data-analytics']//button[@id='socialWishlist']")).click();
List<WebElement> allSocialLink = driver.findElements(By.xpath("//div[@class='d-flex social-container']//a"));

for(WebElement alllink:allSocialLink) {
	String links = alllink.getDomAttribute("href");
//	System.out.println(links);
	try {
	URL url = new URL(links);
		HttpURLConnection httpconn =(HttpURLConnection)url.openConnection();
		int statusCode = httpconn.getResponseCode();
		if(statusCode>=400) {
			System.out.println(links+" "+statusCode);
		}
}catch(Exception e) { System.out.println("no more broken link");}
	

         
       

}
}
}
