package Imp_Selenium_Script;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Cricbuzz_bowl_Script {
	@Test
	public void CricbuzzTest()
	{
		//String playername="Maheesh Theekshana";
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter player name: ");
        String playername = scanner.nextLine();

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cricbuzz.com/");	
		driver.manage().window().maximize();
	    driver.findElement(By.xpath("//a[text()='Rankings']")).click();
	    driver.findElement(By.xpath("//a[text()='Bowling']")).click();
	    driver.findElement(By.linkText("ODI")).click();
	    String rating=driver.findElement(By.xpath("//a[.='"+playername+"']/ancestor::div[@class='cb-col cb-col-100 cb-font-14 cb-lst-itm text-center']/descendant::div[@class='cb-col cb-col-17 cb-rank-tbl pull-right']")).getText();
	    String country=driver.findElement(By.xpath("//a[text()='"+playername+"']/../div[@class='cb-font-12 text-gray']")).getText();
	    System.out.println("The player name is : "+playername+" rating of the player is: "+rating+" and counrty: "+country);
	    driver.quit();
	

}
}




