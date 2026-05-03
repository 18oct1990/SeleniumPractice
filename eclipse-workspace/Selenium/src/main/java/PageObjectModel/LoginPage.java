package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	//1) Create Constructor to get driver
	
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;	}
	
	//2) Create Locators for Login Page
	


	By textUser = By.xpath("//input[@placeholder='Username']");
	By textPass =By.xpath("//input[@placeholder='Password']");
	By btnLogin =By.xpath("//button[normalize-space()='Login']");
	
	//3) Create Action methods	
	
	public void setUsername(String username)
	{
		driver.findElement(textUser).sendKeys(username);
	}
	
	public void setPassword(String password)
	{
		driver.findElement(textPass).sendKeys(password);;
	}
	
	public void login()
	{
		driver.findElement(btnLogin).click();
	}

}
