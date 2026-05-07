package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
	
	
	
//1) Create constructor and add PageFactory class -  PageFactory is not required
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
//2) Add WebElements
	
	@FindBy(xpath = "//a[normalize-space()='My Account']")
	WebElement linkMyAcc;
	
//3) Add Action Methods
	
	public void clickMyAccLink()
	{
		linkMyAcc.click();
	}
	
}


