package Selenium;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {
	
	public static void main(String[]args)
	{
		screenshotTest();
	}

	public static  void screenshotTest() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://gst.gov.in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		TakesScreenshot sc = (TakesScreenshot)driver;
		File source =sc.getScreenshotAs(OutputType.FILE);
		File target = new File("C:\\Users\\AmitkumarSingh\\eclipse-workspace\\Selenium\\Screenshots\\gst.png");
		source.renameTo(target);
		
		driver.close();
	}

}
