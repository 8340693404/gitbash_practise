package Imp_Selenium_Script;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Aredbus {
	@Test
	public void Date_Test() throws Throwable {
		//FileInputStream fis = new FileInputStream("C:\\Users\\ASUS\\Desktop\\redbus_excel.xlsx");
		//Workbook wb=WorkbookFactory.create(fis);
		//Sheet sh=wb.createSheet("mithun112233");
		WebDriver driver = new ChromeDriver();
         Actions action = new Actions(driver);
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
         driver.get("https://www.redbus.in/");
         driver.findElement(By.xpath("//div[text()='From']")).click();
         driver.findElement(By.xpath("//div[text()='Bangalore']")).click() ;
         action.click(driver.findElement(By.xpath("//div[text()='To']"))).perform();
        driver.findElement(By.xpath("//div[text()='Hyderabad']")).click() ;
        driver.findElement(By.xpath("//span[text()='Date of Journey']")).click();
        driver.findElement(By.xpath("//span[text()='19']")).click();
        driver.findElement(By.xpath("//button[@class='primaryButton___2f7bf2 searchButtonWrapper___90670b']")).click();
        driver.findElement(By.xpath("//li[@class='tupleWrapper___da903c undefined animate__ind-search-styles-module-scss-PfFt3    ']/child::button[@class='primaryButton___2f7bf2 viewSeatsBtn___3f5f2a']")).click();
        driver.findElement(By.xpath("//span[@id='A3'] ")).click();
        System.out.println("hii");
        
        //Row row=sh.createRow(1);
			
			//row.createCell(0).setCellValue(1);
		//	row.createCell(1).setCellValue(2);
         //FileOutputStream fos = new FileOutputStream("C:\\Users\\ASUS\\Desktop\\redbus_excel.xlsx");
         //wb.write(fos);
          //wb.close();
        
        
         
         

}
}