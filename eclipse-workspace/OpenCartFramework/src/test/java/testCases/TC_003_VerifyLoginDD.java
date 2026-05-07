package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.Dashboard;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_003_VerifyLoginDD extends BaseClass {
	
	
		
		@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)	
		public void LoginDDTest(String Username, String Password, String Exp)
		{
			
			logger.info("----TC_003_VerifyLoginDD Execution Started----");
			try 
			{
			HomePage hp = new HomePage(driver);
			hp.clickMyAccLink();
			
			LoginPage lp = new LoginPage(driver);
			lp.setUsername(Username);
			lp.setPassword(Password);
			lp.clickLoginButton();
			Thread.sleep(4000);
			
			Dashboard db = new Dashboard(driver);
			Boolean dashboardDisplayed=db.verifyDashboardPage();
			
			if (Exp.equalsIgnoreCase("Valid"))
			{
				if(dashboardDisplayed==true)
				{
					db.clickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
			}
			if (Exp.equalsIgnoreCase("Invalid"))
			{
				if(dashboardDisplayed==true)
				{
					db.clickLogout();
					Assert.assertTrue(false);
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
			} catch(Exception e)
			{
				logger.error("Exception is" +e);
				Assert.assertTrue(false);
			}
			
			logger.info("----TC_003_VerifyLoginDD Execution Completed----");
		}

	

}
