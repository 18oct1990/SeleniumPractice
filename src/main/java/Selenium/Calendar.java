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


public class Calendar {
		
		public static void main(String[] args) throws InterruptedException {
		
			Calendar cal= new Calendar();	
			cal.calendarText();	
		
		}

		public void calendarText() throws InterruptedException {
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://www.globalsqa.com/demo-site/datepicker/");
			driver.manage().window().maximize();
			
			//Switch to frame
			WebElement frm=driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
			driver.switchTo().frame(frm);
			
			// Click on date picker
			driver.findElement(By.xpath("//input[@id='datepicker']")).click();
			
			//Input for selecting date
			String month = "July";
		    String year ="2026";
		    String date ="10";
			
			while(true)
			{
				String currentMonth =driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
				String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
				
				if(currentMonth.equals(month) && currentYear.equals(year))
				{
					break;
				}
				
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			}
			
			List <WebElement> dates =driver.findElements(By.xpath("//tbody//tr//td//a"));
			
			
			for(int i=0; i<dates.size(); i++)
			{
				String dt =dates.get(i).getText();
				if(dt.equals(date))
				{
					dates.get(i).click();
					Thread.sleep(3000);
					break;
				}
			}
			
			
			
			
			driver.quit();
			 
			 
			 
		}
	}


