package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Cricbuzz_Bat_Sel_Script {
	@Test
	public void sampleTest()
	{
		//String playername="KL Rahul";

		
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter player name: ");
        String playername = scanner.nextLine();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cricbuzz.com/");	
		driver.manage().window().maximize();
	    driver.findElement(By.xpath("//a[text()='Rankings']")).click();
	    driver.findElement(By.linkText("ODI")).click();
	   
	List<WebElement> players=driver.findElements(By.xpath("//div[@class='cb-col cb-col-100 cb-padding-left0']/descendant::a[@class='text-hvr-underline text-bold cb-font-16']"));
	
	for(WebElement play:players) {
		
		System.out.println( play.getText());
		}
	
	List<WebElement> rates=driver.findElements(By.xpath("//div[@class='cb-col cb-col-100 cb-padding-left0']/descendant::div[@class='cb-col cb-col-17 cb-rank-tbl pull-right']"));
	for(WebElement rr:rates) {
		System.out.println(rr.getText());
		
		
		
		
	}
	

}

	
}















//System.out.println("Player Name : " + play + ", RATING : " + rr);
