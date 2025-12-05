package Imp_Selenium_Script;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Handle_Dynamic_Table {

	@Test
	public void Dynamic() {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,1800)");

		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table table-striped']/tbody/tr"));
		int count = rows.size();
		System.out.println(count);

		for (int r = 1; r <= count; r++) {
			WebElement name = driver
					.findElement(By.xpath("//table[@class='table table-striped']/tbody/tr[" + r + "]//td[1]")); // td=column,which
																												// is
																												// fixed
																												// in
																												// td[1]
			// System.out.println(name.getText());
			if (name.getText().equals("Chrome")) {
				String cpuload = driver
						.findElement(By
								.xpath("//td[normalize-space()='Chrome']//following-sibling::td[contains(text(),'%')]"))
						.getText();
				String value = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
				if (value.contains(cpuload)) {
					System.out.println("match cpuload value");
				} else
					System.out.println("not matched");
			}

		}

	}

	@Test
	public void Dynamic1() {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1800)");
		List<WebElement> totalrows = driver.findElements(By.xpath("//table[@class='table table-striped']/tbody/tr"));
		int count1 = totalrows.size();
		// System.out.println(count1);

		for (int i = 1; i <= count1; i++) {
			WebElement name1 = driver
					.findElement(By.xpath("//table[@class=\"table table-striped\"]/tbody/tr[" + i + "]//td[1]"));
			if (name1.getText().equals("Chrome")) {
				String cpu = driver
						.findElement(By
								.xpath("//td[normalize-space()='Chrome']/following-sibling::td[contains(text(),'%')]"))
						.getText();
				System.out.println(cpu);
				String value1 = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
				System.out.println(value1);
				if (value1.contains(cpu)) {
					System.out.println("matched");
				} else
					System.out.println("not matched");
			}
		}

	}

	@Test
	public void page() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Name");
		String name = s.nextLine();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1500)");
		WebElement next = driver.findElement(By.id("example_next"));
		boolean flag = false;
		// System.out.println(page5);
		for (;;) {
			List<WebElement> students = driver.findElements(By.className("sorting_1"));
			try {
				for (WebElement student : students) {
					if (name.equals(student.getText())) {
						System.out.println(student.getText());
						flag = true;
						break;
					}
				}
				next.click();
			} catch (Exception e) {
				
				next = driver.findElement(By.id("example_next"));
			}
			if (flag == true)
				break;
		}
		driver.quit();
	}

	@Test
	public void Pagination() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the Name");
		String name = s.next();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement totalpage = driver.findElement(By.xpath("//ul[@id='pagination']"));
		Actions action = new Actions(driver);
		action.scrollToElement(totalpage).build().perform();
		List<WebElement> singlepage = driver.findElements(By.xpath("//ul[@class='pagination']/child::li"));
		for (int i = 0; i <= singlepage.size() - 1; i++) {
			try {

				driver.findElement(
						By.xpath("//table[@id='productTable']/tbody/tr[contains(.,'" + name + "')]/td[4]/input"))
						.click();
				String price = driver
						.findElement(By.xpath("//table[@id='productTable']/tbody/tr[contains(.,'" + name + "')]/td[3]"))
						.getText();

				System.out.println(price);
				break;
			} catch (Exception e) {
				singlepage.get(i).click();
			}

		}

		driver.quit();

	}

	@Test
	public void Page22() {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1800)");
		List<WebElement> rr = driver.findElements(By.xpath("//table[@class='table table-striped']/tbody/tr"));
		for (int j = 1; j < rr.size(); j++) {
			WebElement nn = driver
					.findElement(By.xpath("//table[@class='table table-striped']/tbody/tr[" + j + "]//td[1]"));
			if (nn.getText().equals("Chrome")) {
				String c = driver
						.findElement(
								By.xpath("//td[normalize-space()='Chrome']/following-sibling::td[contains(.,'%')]"))
						.getText();
				System.out.println(c);
				String vv = driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
				System.out.println(vv);
				if (vv.contains(c)) {
					System.out.println("done");
				} else
					System.out.println("not");

			}
		}

		}
	
	@Test
	public void B_Demo() {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://blazedemo.com/reserve.php");
		driver.manage().window().maximize();
		String amount = driver.findElement(By.xpath("//table[@class='table']/tbody/tr[3]/td[6]")).getText();
		System.out.println(amount);
		if (amount.equals("$200.98")) {
			driver.findElement(By.xpath("(//input[@type='submit'])[position()=3]")).click();
	}
		System.out.println("done");

	}
	
	@Test
	public void C_Demo() {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1800)");
		WebElement dd = driver.findElement(By.name("example_length"));
        Select mm = new Select(dd);
        mm.selectByVisibleText("All");
      String name=  driver.findElement(By.xpath("//td[text()='Olivia Wilson']")).getText();
      System.out.println(name);
      
		
	
	
	
	
	}
	
}








	