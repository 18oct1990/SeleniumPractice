package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckTitle {
	
	WebDriver driver;


	@Test(priority=1,groups= {"smoke"})
	public void login()
	{
		
		//ChromeOptions options =new ChromeOptions();
		//options.addArguments("headless=true");
		
		//driver = new ChromeDriver(options);
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Assert.assertTrue(true);
		
	}
	
	@Test(priority=2,dependsOnMethods={"login"}, groups= {"smoke"})
	public void checkTitle()
	{
		System.out.println("Title");
		Assert.assertTrue(true);
	}
	
	@Test(priority=3)
	public void logout()
	{
		System.out.println("Logout");
		Assert.assertTrue(true);
	}

}

