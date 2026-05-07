package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Dashboard;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC_002_VerifyLogin extends BaseClass 
{
	

	@Test
	public void testLoginfunctionality()
	{
		logger.info("-----TC_002_VerifyLogin execution started----");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccLink();
		logger.info("Clicked on MyAccountLink");
		
		LoginPage lp = new LoginPage(driver);
		lp.setUsername(p.getProperty("Username"));
		lp.setPassword(p.getProperty("Password"));
		lp.clickLoginButton();
		
		logger.info("Clicked on Login button");
		
		Dashboard db = new Dashboard(driver);
		Boolean dashboardDisplayed=db.verifyDashboardPage();
		
		Assert.assertTrue(dashboardDisplayed);
		logger.info("-----TC_002_VerifyLogin execution completed----");
		}
		
		catch(Exception e)
		{
			logger.error("Following exception occured"+ e);
			Assert.assertTrue(false);
		}
	
		
	}

}
