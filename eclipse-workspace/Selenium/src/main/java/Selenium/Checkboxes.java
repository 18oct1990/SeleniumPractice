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


public class Checkboxes {
		
		public static void main(String[] args) throws InterruptedException {
		
			Checkboxes wh= new Checkboxes();	
			wh.CheckboxTest();	
		
		}

		public void CheckboxTest() throws InterruptedException {
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			
			//Select all checkboxes
			List <WebElement> checkBoxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
			 
			for(int i=0; i<checkBoxes.size(); i++)
			{
				checkBoxes.get(i).click();
			}
			
			Thread.sleep(2000);
			
			 driver.quit();
		
			
			 driver.quit();
			 
			 
		}
	}


