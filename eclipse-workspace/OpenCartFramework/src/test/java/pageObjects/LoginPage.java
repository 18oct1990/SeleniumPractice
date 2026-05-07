package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath ="//input[@id='username']")
	WebElement textUsername;
	
	@FindBy (xpath ="//input[@id='password']")
	WebElement textPassword;
	
	@FindBy (xpath ="//input[@name='login']")
	WebElement clickLogin;
	
	public void setUsername(String username)
	{
		textUsername.sendKeys(username);
	}
	
	public void setPassword(String password)
	{
		textPassword.sendKeys(password);
	}
	
	public void clickLoginButton()
	{
		clickLogin.click();
	}
	
	


	
}
