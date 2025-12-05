package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableSel {

	public static void main(String[] args) {
		String expectedName="VR Headset";
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	boolean flag = true;
	int page=1;
	while(flag) {
		
		WebElement table = driver.findElement(By.id("productTable"));
		driver.findElement(By.xpath("//a[text()='"+page+"']")).click();
		 List<WebElement> datas = table.findElements(By.tagName("td"));
		 for(WebElement data: datas ) {
			 if(data.getText().contains(expectedName)) {
				 driver.findElement(By.xpath("//td[text()='"+expectedName+"']/../td[4]/input")).click();
					String price = driver.findElement(By.xpath("//td[text()='"+expectedName+"']/../td[3]")).getText();
					System.out.println(price);
					flag=false;
			 }
		 }
		 page++;
	}
		

	}

}
