package Imp_Selenium_Script;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Akhushals {
	@Test
	public void Khu_Test() throws Throwable {
		
		WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.kushals.com/");
			 FileInputStream fis =new FileInputStream("./configdata/sel_khu.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			
			List<WebElement> homeele = driver.findElements(By.xpath("//div[@class='navigation navigation--main']//li[contains(@class,'ct_navigation_item  navigation_ite')]"));
			for(WebElement elements:homeele) {
				int count=0;
				System.out.println(elements.getText());
				 wb.getSheet("khushal").getRow(0).createCell(0).setCellValue(elements.getText());
				 FileOutputStream fos = new FileOutputStream("./configdata/sel_khu.xlsx");
				 wb.write(fos);
				 count++;
			}
			wb.close();
			driver.quit();
		}

	}


