package Selenium;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Keyboard {
	
	public static void main (String[] args) throws InterruptedException
	{
		Keyboard kb = new Keyboard();
		kb.keyboardTest();
	}

	public void keyboardTest() throws InterruptedException 
	

	{
		//WebDriverManager automatically detects the OS and downloads webdrives and cache it
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// Take locator of source
		// Take locator of target
		// Add text in source
		// Select All using CTRL+A
		// Copy using CTRL+C
		// Press TAB
		// Paste using CTRL+V
		
		
		driver.findElement(By.xpath("//textarea[@class='inputText' and @id='inputText1']")).sendKeys("Welcome to the Selenium");
		
		Actions ac = new Actions(driver);
		
		ac.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		ac.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		ac.keyDown(Keys.TAB).keyDown(Keys.UP).perform();
		
		ac.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
		WebElement feedback =driver.findElement(By.xpath("//a[normalize-space()='Feedback']"));
		
		//Open URL in new browser
		ac.keyDown(Keys.CONTROL).click(feedback).keyUp(Keys.CONTROL).perform();
		Thread.sleep(3000);
		
		Set <String>winhandles =driver.getWindowHandles();
		
		List <String> handles = new ArrayList(winhandles);
		
		
		String activeHandle =handles.get(1);
		
		driver.switchTo().window(activeHandle);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		
		WebElement feedbackMess =driver.findElement(By.xpath("//textarea[@id='id_message']"));
		feedbackMess.sendKeys("I am happy");
		
		
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
	}

}
;