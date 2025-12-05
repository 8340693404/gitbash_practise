package Imp_Selenium_Script;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_Flip {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();

		driver.get("https://www.flipkart.com/");
        driver.findElement(By.name("q")).sendKeys("mobile"+Keys.ENTER);
        driver.findElement(By.xpath("//div[text()='Google']")).click();
        Thread.sleep(Duration.ofSeconds(2));
        List<WebElement>mobilename=driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
        List<WebElement>price=driver.findElements(By.xpath("//div[@class='KzDlHZ']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']"));
        int size = mobilename.size();
		System.out.println(size);
		FileInputStream fis = new FileInputStream("./configdata/mob_excel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.createSheet();
		FileOutputStream fos = new FileOutputStream("./configdata/mob_excel.xlsx");
		for(int i = 0;i<size;i++) {
			String mobname = mobilename.get(i).getText().substring(0, 7);
			String mobprice=price.get(i).getText();
			System.out.println(mobname+"  =  "+mobprice);
			Row row = sheet.createRow(i);
			row.createCell(0).setCellValue(mobname);
			row.createCell(1).setCellValue(mobprice);
		}
		wb.write(fos);
		wb.close();	
	


}



        
        //=====OR========
        
       // for(WebElement list:mobilename) {
    	//	String name = list.getText();
    		//System.out.print(name+" - ");
    		//System.out.println(list.findElement(By.xpath("//div[.='"+name+"']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']")).getText());
        
        
  
        
		

	

	
}
