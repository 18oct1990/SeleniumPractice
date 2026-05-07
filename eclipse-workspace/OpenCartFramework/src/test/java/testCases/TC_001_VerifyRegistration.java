package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.hc.core5.util.Timeout;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.BasePage;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC_001_VerifyRegistration extends BaseClass {
	
	

	@Test
	public void verifyRegistration()
	{

		logger.info("-----Execution started for TC verifyRegistration-----" );
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccLink();
		logger.info("Clicked on MyAccountLink");
		
		RegistrationPage rp = new RegistrationPage(driver);
		logger.info("Entering username and password");
		rp.setEmailAddress(randomString()+"@gmail.com");
		rp.setPassword(randomAplhaNumeric());
		logger.info("Entered username and password");
		rp.clickRegister();
		logger.info("Clicked on Register button");
		String loginMess =rp.getConfirmationMsg();
		
		Assert.assertEquals (loginMess,"Hello" );
		logger.info("Verified the title of the page");
		}
		catch(Exception e)
		{
			logger.error("Test failed due to:" +e);
			logger.debug("Debug logs");
			Assert.fail();
		}
		
	}
	
	
	
	

}
