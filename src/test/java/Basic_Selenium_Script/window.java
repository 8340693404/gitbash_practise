package Basic_Selenium_Script;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class window {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/windows");
		//String pw=driver.getWindowHandle();
		//driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		//Set<String>allWid=driver.getWindowHandles();
		//for(String id:allWid) {
		//	if(!id.equals(pw)) {
			//	driver.switchTo().window(id);
		//	break;
		//	}
		//}
				//String currUrl=driver.getCurrentUrl();
				//System.out.println(currUrl);
				//driver.switchTo().window(pw);
				//String actUrl=driver.getCurrentUrl();
				//System.out.println(actUrl);
}
	

	}


