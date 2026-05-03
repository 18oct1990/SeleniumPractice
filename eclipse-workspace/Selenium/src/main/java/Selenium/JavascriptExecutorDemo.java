package Selenium;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavascriptExecutorDemo {
	
	public static void main (String[] args) throws InterruptedException
	{
		JavascriptExecutorDemo kb = new JavascriptExecutorDemo();
		kb.JavascriptExecutorTest();
	}

	public void JavascriptExecutorTest() throws InterruptedException 
	

	{
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement name =driver.findElement(By.xpath("//input[@id='name']"));
		
		// JavascriptExecutor is an interface
		// Action methods doesn't work sometimes, to fix code need to be added in JS
		// Perform typecasting
		// call executeScriptmethod
		
		// Script to add Name
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','Amit')",name);
		
		
		// Script to click
		WebElement checkBox =driver.findElement(By.xpath("//input[@id='sunday']"));
		js.executeScript("arguments[0].click()",checkBox);
		
		
		//script to scroll page
		
		WebElement scroll=driver.findElement(By.xpath("//input[@id='input1']"));
		js.executeScript("arguments[0].scrollIntoView()",scroll);
		
		//change the resolution of the page
		js.executeScript("document.body.style.zoom='200%'");
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
	}

}
;