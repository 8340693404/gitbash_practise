package Imp_Selenium_Script;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.annotations.Test;

	import java.time.Duration;
	import java.util.List;

	public class Olympic1 {

	    @Test
	    public void olympicsText() {
	        String category = "Men'S Light Heavy (75-81kg)";
	        String playername = "Imam KHATAEV";

	        WebDriver driver = null;

	        try {
	            driver = new ChromeDriver();
	            Actions action = new Actions(driver);
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));

	            driver.manage().window().maximize();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
	            driver.get("https://www.olympics.com/en/olympic-games/tokyo-2020");

	            driver.findElement(By.id("onetrust-accept-btn-handler")).click();
	            driver.findElement(By.linkText("Results")).click();
	            action.scrollByAmount(0, 2000).perform();

	            driver.findElement(By.xpath("//p[text()='Boxing']")).click();
	            driver.findElement(By.xpath("//span[text()='Event']")).click();

	            List<WebElement> list = driver.findElements(By.xpath("//div[@data-cy='inline-wizard-events']//button"));
	            for (WebElement element : list) {
	                String text = element.getText();
	                if (text.equalsIgnoreCase(category)) { 
	                    element.click();
	                    break;
	                }
	            }

	            driver.findElement(By.xpath("//span[.='Go']")).click();

	            String country = driver.findElement(By.xpath(
	                "//h3[text()='" + playername + "']/ancestor::div/preceding-sibling::div//span[contains(@class,'sc-3431cf63-1')]"
	            )).getText();

	            System.out.println("Player Name : " + playername + ", Country : " + country);

	        } catch (Exception e) {
	            System.out.println("An error occurred: " + e.getMessage());
	        
	        }
	    }
	}



