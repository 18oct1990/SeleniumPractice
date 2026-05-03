package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFiles {


		public static void main(String[] args) throws InterruptedException {
		
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			
			String file1 = "C:\\Users\\AmitkumarSingh\\Desktop\\PNG_Connectin.txt";
			String file2 = "C:\\Users\\AmitkumarSingh\\Desktop\\Addresses.txt";
			
			driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1 +"\n"+ file2);
			
			Thread.sleep(6000);
			
			driver.close();
		
		}

}
