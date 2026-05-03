package Selenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Table {
		
		public static void main(String[] args) throws InterruptedException {
		
			Table tb= new Table();	
			tb.TableTest();	
		
		}

		public void TableTest() throws InterruptedException {
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://www.gst.gov.in/");
			driver.manage().window().maximize();
			
			//Find Rows
			List<WebElement> rows =driver.findElements(By.xpath("//table[@class='col-xs-12 panl newse']//tr"));
			int rowCount =rows.size();
			System.out.println(rowCount);
			
			//Find Columns
			
			List<WebElement> columns =driver.findElements(By.xpath("//table[@class='col-xs-12 panl newse']//tr[1]//td"));
			int columnCount =columns.size();
			System.out.println(columnCount);
			
			//Print all values from the table
			
			/*for(int r=1;r<=rowCount; r++ )
			{
				for(int j=1;j<=columnCount; j++)
				{
					String value =driver.findElement(By.xpath("//table[@class='col-xs-12 panl newse']//tr["+r+"]//td["+j+"]")).getText();
					System.out.println(value);
				}
				System.out.println();
			
			}*/
			
			//print data where date is Apr 16th, 2026 (Second Row)
			
			for (int r=1;r<=rowCount; r++)
			{
				String date =driver.findElement(By.xpath("//table[@class='col-xs-12 panl newse']//tr["+r+"]//td[1]")).getText();
			
			if (date.contains("Apr 16th, 2026"))
					{
						String data = driver.findElement(By.xpath("//table[@class='col-xs-12 panl newse']//tr["+r+"]//td[1]")).getText();
						System.out.println(data);
					}
			
			}
			
			driver.quit();
			 
			 
			 
		}
	}


