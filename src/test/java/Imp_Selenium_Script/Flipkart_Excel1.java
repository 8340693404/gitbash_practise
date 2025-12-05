package Imp_Selenium_Script;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;


public class Flipkart_Excel1 {

		@Test
		public void flipkart22() throws Throwable {
			WebDriver driver  = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.flipkart.com/");
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Laptop"+Keys.ENTER);
			List<WebElement> elename = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
			List<WebElement> eleprice = driver.findElements(By.xpath("//div[@class='KzDlHZ']/following::div[7]"));
			int size = elename.size();
			System.out.println(size);
			FileInputStream fis = new FileInputStream("./configdata/flipexcel.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sheet = wb.createSheet();
			FileOutputStream fos = new FileOutputStream("./configdata/flipexcel.xlsx");
			for(int i = 0;i<size;i++) {
				String lpname = elename.get(i).getText().substring(0, 7);
				String lpprice=eleprice.get(i).getText();
				System.out.println(lpname+"  =  "+lpprice);
				Row row = sheet.createRow(i);
				row.createCell(0).setCellValue(lpname);
				row.createCell(1).setCellValue(lpprice);
			}
			wb.write(fos);
			wb.close();	
		}

	

	}


