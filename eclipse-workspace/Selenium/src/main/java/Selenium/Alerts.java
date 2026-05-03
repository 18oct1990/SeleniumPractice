package Selenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Alerts {
		
		public static void main(String[] args) throws InterruptedException {
		
			Alerts wh= new Alerts();	
			wh.AlertTest();	
		
		}

		public void AlertTest() throws InterruptedException {
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			
			//Simple Alert
			/*WebElement simpleAlert =driver.findElement(By.xpath("//button[@id='alertBtn']"));
			simpleAlert.click();
			Thread.sleep(2000);
			Alert myAlert =driver.switchTo().alert();
			String alertText =myAlert.getText();
			if (alertText.equals("I am an alert box!"))
			{
				System.out.println("Text matches");
			}
			
			 
			driver.switchTo().alert().accept();
			Thread.sleep(2000);*/
			
			//Prompting Alert
			driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
			Alert myAlert2 =driver.switchTo().alert();
			myAlert2.sendKeys("Amit Singh");
			Thread.sleep(2000);
			myAlert2.accept();
			Thread.sleep(2000);
			
			//Switching to Alert using Explicit wait
			
			/*driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
			
			WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));
			Alert myAlert =myWait.until(ExpectedConditions.alertIsPresent());
			
			myAlert.sendKeys("Amit Singh");
			Thread.sleep(2000);
			myAlert.accept();
			Thread.sleep(2000);*/
			
			
			// Authentication Aler popup
			
		
			//driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
			//driver.manage().window().maximize();
			//Thread.sleep(4000);
			
			driver.close();
			 
			 
		}
	}

