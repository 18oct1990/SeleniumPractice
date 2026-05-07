package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.Logger;		 //Imp for logger
import org.apache.logging.log4j.LogManager;	//Imp for logger

public class BaseClass {
	
	public static WebDriver driver;
	public Properties p;
	public Logger logger; //log4j

	

	@Parameters({"os","browser"})
	@BeforeClass
	public void setup(String os, String browser) throws IOException
	{	
		
		p = new Properties();
		FileInputStream fis = new FileInputStream(".//src//test//resources//property.properties");
		p.load(fis);
		
		logger=LogManager.getLogger(this.getClass());
		
		switch(browser.toLowerCase()) 
		{
			case "chrome": driver = new ChromeDriver(); break;
			case "firefox": driver=new FirefoxDriver(); break;
			default: System.out.println("Incorrect Browser Name"); return;
		}
		//driver = new ChromeDriver();
		driver.get(p.getProperty("URL"));
		//driver.get("https://practice.automationtesting.in/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.close();
	}
	
	public String randomString()
	{
		String generatedString =RandomStringUtils.randomAlphabetic(7);
		return generatedString;
		
	}
	
	public String randomAplhaNumeric()
	{
		String generatedString =RandomStringUtils.randomAlphabetic(4);
		String generatedNumber= RandomStringUtils.randomNumeric(4);
		return generatedString+"@!#"+generatedNumber;
		
	} 
	
	public String captureScreenshot(String tname)
	{
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm");
		Date dt = new Date();
		String timestamp =df.format(dt);

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String targetFilePath = ".\\screenshots" +tname + "_" + timestamp +".png";
		File targetFile = new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}
	

}
	