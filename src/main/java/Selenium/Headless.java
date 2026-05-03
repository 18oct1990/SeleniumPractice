package Selenium;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class Headless {
	
	public static void main(String[]args)
	{
		headlessTest();
	}

	public static  void headlessTest() {
		
		// Running the script in headless mode
		ChromeOptions options =new ChromeOptions();
		options.addArguments("headless=New");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://gst.gov.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// Take screenshot using TakesScreenshot interface
		TakesScreenshot sc = (TakesScreenshot)driver;
		File source =sc.getScreenshotAs(OutputType.FILE);
		File target = new File("C:\\Users\\AmitkumarSingh\\eclipse-workspace\\Selenium\\Screenshots\\gst.png");
		source.renameTo(target);
		
		driver.close();
	}

}
