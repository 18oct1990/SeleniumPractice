package Selenium;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class VerifyTitle {
	
	public static void main(String[] args) throws InterruptedException {
	
	VerifyTitle vt= new VerifyTitle();	
	vt.allTest();	
	
	}

	public void allTest() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		System.out.println (driver.getTitle());
		System.out.println (driver.getWindowHandle());
		
		//Explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement orangeHRM =wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//a[normalize-space()='OrangeHRM, Inc']"))));
		orangeHRM.click();
		
		//Fluent wait
		 Wait<WebDriver> fwait =new FluentWait<WebDriver>(driver)
				 .withTimeout(Duration.ofSeconds(10))
				 .pollingEvery(Duration.ofSeconds(10));
				 
	
		
		//WebElement enterName =driver.findElement(By.cssSelector("[placeholder='Enter Name']"));
		//enterName.sendKeys("David");
		
		//WebElement search =driver.findElement(By.xpath("//input[@class='wikipedia-search-input'][@id=\"Wikipedia1_wikipedia-search-input\"]"));
		//search.sendKeys("Search");
		
		//Thread.sleep(2000);
		
		
		//WebElement orangeHRM =driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"));
		//orangeHRM.click();
	
		
		
		 Set <String>winhan = driver.getWindowHandles();
		 System.out.println(winhan);
		 driver.quit();
	
    }
}



