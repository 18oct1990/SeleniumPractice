package Selenium;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class BrokenLinks {
		
		public static void main(String[] args) throws InterruptedException, IOException {
			
			ChromeOptions options = new ChromeOptions();
			options.addArguments("Headless=New");
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver(options);
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			
			
			//1) Find all links
			List<WebElement> links =driver.findElements(By.xpath("//a"));
			System.out.println("Total number of links are: " +links.size());
			
			//2) Read all the links and consider only which has href tags
			
			int counter =0;
			
			for(WebElement link:links)
			{
				
				String attr=link.getAttribute("href");
				
				if (attr == null || attr.isEmpty())
				{
					System.out.println("----------------------------Not possible to check as required field i empty");
					continue;
				}
				
				//3) Hit URL to the server by crating a connection
				
				URL linkURL = new URL(attr); //convert String to URL
				HttpURLConnection conn=(HttpURLConnection) linkURL.openConnection();//Open connection to server
				conn.connect(); // Connect to server and send request to server
				
				//Compare response code
				if (conn.getResponseCode()>=400)
				{	
					System.out.println(linkURL +"--------------------------Broken Link" );
					counter = counter +1;
					
				}
				else
				{
					System.out.println(linkURL +"-------------------------It is not a broken link");
				}
				
				
				
			}
			
			System.out.println("Total number of broken links are: " +counter);
			
			
			
		
		}
	}


;