package Selenium;

import java.time.Duration;
import java.util.ArrayList;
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

public class WindowHandle {
	
	public static void main(String[] args) throws InterruptedException {
	
		WindowHandle wh= new WindowHandle();	
		wh.windowHandleTest();	
	
	}

	public void windowHandleTest() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	
		 WebElement orangeHRM =driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"));
		 orangeHRM.click();
		 
		//Approach1
		 Set <String>windowIds =driver.getWindowHandles();
		 List <String> windowLists = new ArrayList(windowIds);
		 String parentWindow = windowLists.get(0);
		 String childWindow = windowLists.get(1);
		 
		 driver.switchTo().window(childWindow);
		 System.out.println(driver.getTitle());
		 
		 //Approach2
		 
		 for (String windowID:windowIds)
		 {
			 String windowTitle =driver.switchTo().window(windowID).getTitle();
			 
			 if (windowTitle.equals("OrangeHRM: All in One HR Software for Businesses"))
			 {
				 System.out.println("User is on child page");
				
			 }
			 else
			 {
				 System.out.println(driver.getTitle());
			 }
			 
		 }
		 
		 driver.quit();
		 

	
    }
}




