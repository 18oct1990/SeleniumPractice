package Selenium;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensions {

	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions options = new ChromeOptions();
		
		File file = new File ( "C:\\Users\\AmitkumarSingh\\Desktop\\TR\\SelectorsHub-Chrome-Web-Store.crx");
		
		
		options.addExtensions(file);
		
		WebDriver driver = new ChromeDriver(options);
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
	
		driver.manage().window().maximize();
		
		

}
}