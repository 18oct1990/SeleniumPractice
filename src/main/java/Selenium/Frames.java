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


public class Frames {
		
		public static void main(String[] args) throws InterruptedException {
		
			Frames fr= new Frames();	
			fr.FrameTest();	
		
		}

		public void FrameTest() throws InterruptedException {
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://ui.vision/demo/webtest/frames/");
			driver.manage().window().maximize();
			
			WebElement frame4 = driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
			driver.switchTo().frame(frame4);
			
			driver.findElement(By.xpath("//input[@name='mytext4']")).sendKeys("Welcome to frame 4");
			Thread.sleep(2000);
			
			driver.switchTo().defaultContent();
			
			WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
			driver.switchTo().frame(frame1);
			driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome to frame 1");
			Thread.sleep(2000);
			
			driver.close();
			 
			 
		}
	}

