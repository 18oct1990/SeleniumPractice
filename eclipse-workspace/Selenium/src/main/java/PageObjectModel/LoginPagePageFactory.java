package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePageFactory {

	//1) Create Constructor to get driver
	
	WebDriver driver;
	public LoginPagePageFactory(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);// Page factory class
	}
	
	//2) Create Locators for Login Page
	
	//By textUser = By.xpath("//input[@placeholder='Username']");
	//By textPass =By.xpath("//input[@placeholder='Password']");
	//By btnLogin =By.xpath("//button[normalize-space()='Login']");
	
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement textUser;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement testPass;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement btnLogin;
	
	//3) Create Action methods	
	
	public void setUsername(String username)
	{
		textUser.sendKeys(username);
	}
	
	public void setPassword(String password)
	{
		testPass.sendKeys(password);
	}
	
	public void login()
	{
		btnLogin.click();
	}

}
