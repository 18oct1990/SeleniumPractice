package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Action {

	
				public static void main(String[] args) throws InterruptedException {
			
				Action ac= new Action();	
				ac.actionTest();	
			
			}

			public void actionTest() throws InterruptedException {
				
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				
				//Implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
			
				
				driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
				driver.manage().window().maximize();
				
				Actions ac = new Actions(driver);
				//ac.moveToElement(null).perform();
				//ac.contextClick().perform();
				//ac.dragAndDrop(null, null).perform();
				//ac.doubleClick().perform();
				//ac.clickAndHold(null).perform();
				
				String attr=driver.findElement(By.xpath("//p[normalize-space()='Username : Admin']")).getAttribute("class");
				System.out.println(attr);
				
				driver.close();
				
	}

}
