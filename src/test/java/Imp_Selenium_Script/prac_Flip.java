package Imp_Selenium_Script;
import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class prac_Flip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				driver.manage().window().maximize();

				driver.get("https://www.flipkart.com/");
				driver.findElement(By.name("q")).sendKeys("Mobiles" , Keys.ENTER);
				driver.findElement(By.xpath("//div[@class='_6i1qKy' and contains(., 'Google')]")).click();
				//Workbook wb = new XSSFWorkbook();
				//Sheet sh=wb.createSheet("mobile");
				//Row row=sh.createRow(0);
				//row.createCell(0).setCellValue("products");
				int page=2;
				for(;;) {
					try {
						
			    driver.findElement(By.xpath("//div[@class='KzDlHZ' and contains(., '(Refurbished) Google Pixel 7a (Charcoal, 128 GB)')]"));
			    List<WebElement> ele3 = driver.findElements(By.xpath("//div[@class='KzDlHZ' and contains(., '(Refurbished) Google ')]"));
			  
			    for(WebElement list : ele3) {
			    	String name=list.getText();
			    	//System.out.print(name+" - ");
					//System.out.println(list.findElement(By.xpath("//div[.='"+name+"']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']")).getText());
			    	System.out.println(name);
			    }
			    break;
			      }
					catch(Exception e) {
						
						List<WebElement> ele2 = driver.findElements(By.xpath("//div[@class='KzDlHZ' and contains(.,'Google')]"));
				
						
						for(WebElement list1 : ele2) {
					    	String name1=list1.getText();
					    	System.out.print(name1+" - ");
							//System.out.println(list1.findElement(By.xpath("//div[.='"+name1+"']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']")).getText());
					    	//System.out.println(name1);
					    	
					    	System.out.println(name1);
					    }
					 
						driver.findElement(By.xpath("//nav[@class='WSL9JP']//a[text()='"+page+"']")).click();
						page++;
						}
					
					}
				class ExcelUtility {
					public String getDataFromExcel(String flipkart, int rowNum, int celNum) throws Exception, IOException  {
						
						FileInputStream fis1=new FileInputStream("./selenium_script_practice/configdata/flipexcel.xlsx");
						Workbook wb=WorkbookFactory.create(fis1);
						String data = wb.getSheet(flipkart).getRow(rowNum).getCell(celNum).getStringCellValue();
						return data;
						
					}
				}



				

	}

}
