package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Z_dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.google.com/");	
		driver.manage().window().maximize();
		driver.findElement(By.name("q")).sendKeys("selenium");
		List<WebElement>total=driver.findElements(By.xpath("//div[@class=\"mkHrUc\"]/descendant::li[@class=\"sbct PZPZlf\"]"));
		//int count = total.size();
		for(WebElement option : total) {
			String optionName =option.getText();
			System.out.println(optionName);
			Thread.sleep(1000);
			if(optionName.equals("selenium python")) {
				option.click();
			}
			
		}
		

	}

}
