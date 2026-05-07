package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage extends BasePage {
	
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}


	
	@FindBy(xpath="//input[@id='reg_email']")
	WebElement textEmailAdd;
	
	@FindBy (xpath="//input[@id='reg_password']")
	WebElement textPassword;
	
	@FindBy (xpath="//input[@name='register']")
	WebElement clkRegister;
	
	@FindBy(xpath="//p[contains(text(),'Hello')]")
	WebElement loginMess;
	
	//Action Class
	
	public void setEmailAddress(String email)
	{
		textEmailAdd.sendKeys(email);
	}
	
	public void setPassword(String password)
	{
		textPassword.sendKeys(password);
	}
	
	public void clickRegister()
	{
		clkRegister.click();
	}
	
	public String getConfirmationMsg()
	{
		String welcomeMessage =loginMess.getText().substring(0, 5);
		return welcomeMessage;
		
	}

	
}

