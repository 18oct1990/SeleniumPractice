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


public class PaginationTable {
		
		public static void main(String[] args) throws InterruptedException {
		
			PaginationTable tb= new PaginationTable();	
			tb.paginationTableTest();	
		
		}

		public void paginationTableTest() throws InterruptedException {
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://ecommerce-playground.lambdatest.io/index.php?route=product/category&path=25_28");
			driver.manage().window().maximize();
			
			//Find page count
			String  pageCount =driver.findElement(By.xpath("//div[contains(text(),'Showing')]")).getText();
			System.out.println(pageCount);
			int page=Integer.parseInt((pageCount.substring(pageCount.indexOf("(")+1,pageCount.indexOf("Pages")-1)));
			
			//Click on all pages
			for(int i=1; i<page; i++)
			{
				WebElement activePage =driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+i+"]"));
				activePage.click();
				
				//Find product names
				List<WebElement> productName =driver.findElements(By.xpath("//a[@class=\"text-ellipsis-2\"]"));
				//Find product price
				List<WebElement> productPrice =driver.findElements(By.xpath("//span[@class=\"price-new\"]"));
				
				//Display Product name and product price
				for (int j=0;j<productName.size();j++)
				{
				System.out.print(productName.get(j).getText()+" - "+productPrice.get(j).getText()+"\tab"); 
				
				}
				System.out.println();
			}
			
			driver.quit();
			 
			 
			 
		}
	}


