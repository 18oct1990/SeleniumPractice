package Selenium;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class SVGElements {
		
		public static void main(String[] args) throws InterruptedException, IOException {
			
			//ChromeOptions options = new ChromeOptions();
			//options.addArguments("Headless=New");
			
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		
			
			driver.get("https://testautomationpractice.blogspot.com/");
			driver.manage().window().maximize();
			
			
			// name attribute is used for SVG element, normal xpath doesn't works here
			boolean svg =driver.findElement(By.xpath("//*[name()='circle' and contains(@cx,'15')]")).isDisplayed();
			System.out.println(svg);
			
			driver.close();
			
			
		
		}
	}


;