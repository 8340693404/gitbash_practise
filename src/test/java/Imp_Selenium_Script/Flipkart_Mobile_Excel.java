package Imp_Selenium_Script;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart_Mobile_Excel {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		driver.get("https://flipkart.com/");
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("mobile", Keys.ENTER);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Workbook wb =new XSSFWorkbook();
		Sheet sh =wb.createSheet("mobile");
		Row row =sh.createRow(0);
		row.createCell(0).setCellValue("product");
		row.createCell(1).setCellValue("price");
		List<WebElement>name=driver.findElements(By.xpath("//div[@class='yKfJKb row']/descendant::div[@class='KzDlHZ']"));
		List<WebElement>price=driver.findElements(By.xpath("//div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']"));
		int rowcount=name.size();
		for(int i=0;i<rowcount;i++) {
			Row r=sh.createRow(i+1);
			r.createCell(0).setCellValue(name.get(i).getText());
			r.createCell(1).setCellValue(price.get(i).getText());
		}
		FileOutputStream fos = new FileOutputStream("mobileexcel11.xlsx");
		wb.write(fos);
		fos.close();
		wb.close();
		System.out.println("done");
	    

	}

}
