package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionSlider {

	
				public static void main(String[] args) throws InterruptedException {
			
				ActionSlider ac= new ActionSlider();	
				ac.actionSliderTest();	
			
			}

			public void actionSliderTest() throws InterruptedException {
				
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				
				//Implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
			
				
				driver.get("https://testautomationpractice.blogspot.com/");
				driver.manage().window().maximize();
				Thread.sleep(4000);
				
				//Minimum Slider
				Actions ac = new Actions(driver);
				WebElement minSlider =driver.findElement(By.xpath("//div[@id='HTML7']//span[1]"));
				System.out.println(minSlider.getLocation()); //812 2025
				Thread.sleep(2000);
				ac.dragAndDropBy(minSlider, 30, 0).perform();
				Thread.sleep(2000);
				System.out.println(minSlider.getLocation());//912 2025
				
				
				//Maximum slider
				
				
				WebElement maxSlider =driver.findElement(By.xpath("//div[@id='HTML7']//span[2]"));
				System.out.println(maxSlider.getLocation()); //812 2025
				Thread.sleep(2000);
				ac.dragAndDropBy(maxSlider, -20, 0).perform();
				Thread.sleep(2000);
				System.out.println(maxSlider.getLocation());//912 2025
				
				driver.close();
				
	}

}
