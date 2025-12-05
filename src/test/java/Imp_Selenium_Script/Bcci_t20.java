			package Imp_Selenium_Script;
			
			import java.time.Duration;
			
			import org.openqa.selenium.By;
			import org.openqa.selenium.WebDriver;
			import org.openqa.selenium.chrome.ChromeDriver;
			import org.testng.annotations.Test;
			
			
			
			public class Bcci_t20 {
				@Test
				public void Cricket(){
			
				
				        WebDriver driver = new ChromeDriver();
				        driver.manage().window().maximize();
				        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
				       
				        driver.get("https://www.bcci.tv/international/men/rankings/test");
				        driver.findElement(By.xpath("//button[text()='T20I']")).click();
				        String countryName = "South Africa";
				        String rating = driver.findElement(By.xpath("//table[@class='table']/tbody/tr[td[contains(.,'" + countryName + "')]]/td[6]")).getText();
				        System.out.println(rating);
				        driver.quit();
				}
			}
			
			
				     
				      
			
			
