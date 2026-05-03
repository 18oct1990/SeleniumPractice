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


public class DropDown {
		
		public static void main(String[] args) throws InterruptedException {
		
			DropDown dd= new DropDown();	
			dd.dropDownTest();	
		
		}

		public void dropDownTest() throws InterruptedException {
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			/*driver.get("https://getbootstrap.com/docs/4.1/components/dropdowns/");
			driver.manage().window().maximize();
			
			//bootstrap dropdown implementation
			driver.findElement(By.xpath("//button[@id='dropdownMenuButton']")).click();	
			Thread.sleep(3000);
			//driver.findElement(By.xpath("//div[@class='dropdown-menu show']//a[@class='dropdown-item'][normalize-space()='Action']")).click();	
			
			 List<WebElement> dropDowns =driver.findElements(By.xpath("//div[@class='dropdown show']//div//a"));
			 System.out.println(dropDowns.size());
			 
			for (int i=0;i<dropDowns.size();i++)
			{
				System.out.println(dropDowns.get(i).getText()); 
				
			}
			 
			 for(WebElement ddList:dropDowns)
			 {
				 System.out.println(ddList.getText());
			 }*/
			
			//Dropdown for Auto Search
			driver.get("https://www.google.com");
			driver.manage().window().maximize();
			
			driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Selenium");
			List <WebElement> options = driver.findElements(By.xpath("//div[@class='aajZCb']//div[@id='Alh6id']//ul/li"));
			System.out.println(options.size());
			
			Thread.sleep(2000);
			
			/*for (int i=0; i<options.size();i++)
			{
			
				if(options.get(i).getText().equals("selenium"))
				{
					options.get(i).click();
					break;
					
				}
			}*/
			
			for( WebElement option : options)
			{
				//System.out.println(option.getText());
				String text = option.getText();
				if (text.equals("selenium"))
				{
		
					option.click();
					break;
						
				}
			}
			Thread.sleep(4000);
			driver.close();
			 
			 
		}
	}

