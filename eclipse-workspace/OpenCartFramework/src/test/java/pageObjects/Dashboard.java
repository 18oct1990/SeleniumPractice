package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Dashboard extends BasePage {

	public Dashboard(WebDriver driver) 
	{
		super(driver);
		
	}
	
	@FindBy(xpath="//a[normalize-space()='Dashboard']")
	WebElement dashboard;
	
	@FindBy(xpath="//a[normalize-space()='Sign out']")
	WebElement clkLogout;
	
	
	public Boolean verifyDashboardPage()
	{
		Boolean isDashDisplayed =dashboard.isDisplayed();
		return isDashDisplayed;
	}
	
	public void clickLogout()
	{
		clkLogout.click();
	}
	
	
	

	

}
