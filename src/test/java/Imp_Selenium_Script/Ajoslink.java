package Imp_Selenium_Script;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class Ajoslink {
	@Test
	
     public void Link() {
      

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.josalukkaseasybuy.com");

            List<WebElement> links = driver.findElements(By.tagName("a"));

            for (WebElement link : links) {
                String href = link.getAttribute("href");

                if (href != null &&
                        (href.contains("facebook.com") ||
                         href.contains("instagram.com") ||
                         href.contains("twitter.com"))) {

                    System.out.println("Social media link found: " + href);
                }
            }

        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
       } 
            driver.quit(); 
        
    }
}
