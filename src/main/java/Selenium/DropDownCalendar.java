package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownCalendar 
{
	public static void main(String[]args) throws InterruptedException
	
	{
		DropDownCalendar ac =new DropDownCalendar();
		ac.advancedCalendarTest();
	}
	
	public void advancedCalendarTest() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.globalsqa.com/demo-site/datepicker/");
		driver.manage().window().maximize();
		
		
		//Input
		String year = "2026";
		String month = "June";
		String Date ="30";
		
		
		driver.findElement(By.xpath("//li[@id='DropDown DatePicker']")).click();
		
		//Switch to frame
		
	
		WebElement frm=driver.findElement(By.xpath("//div[@class='single_tab_div resp-tab-content resp-tab-content-active']//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frm);
		
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		
		
		
		
		
		
		
	}

	

	
}
