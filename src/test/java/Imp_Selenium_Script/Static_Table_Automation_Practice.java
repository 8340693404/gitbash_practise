package Imp_Selenium_Script;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Static_Table_Automation_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		// 1.find total no of rows
		
		int rows=driver.findElements(By.xpath("//table[@name=\"BookTable\"]/descendant::tr")).size();
		System.out.println(rows);
		
		//2.total no of col
		
		int col=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//th")).size();
		System.out.println(col);
		
		//3.read data from specific row and col(5th row ..1st column)
		
		String name=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[5]//td[4]")).getText();
		System.out.println(name);
		
		//4.read data from all rows and col===
		
	//	for(int r=2;r<=rows;r++) {
		//	for(int c=1;c<=col;c++) {
		//
	//	String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
	//	System.out.println(value+"\t");
		//	}
			//System.out.println();
		
		//5..print book names whose author is mukesh===
		
		//for(int r=2;r<=rows;r++) {
			//String authorname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();		
		//if(authorname.equals("Mukesh")) {
			//String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
			
			//System.out.println(bookname+"\t"+authorname);
		
		//6.print all price===
		
		int total=0;
		for(int r=2;r<=rows;r++) {
			String allprice=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();	
			
			total=total+Integer.parseInt(allprice);
			}
            
		System.out.println(total);
		}

		}

	


