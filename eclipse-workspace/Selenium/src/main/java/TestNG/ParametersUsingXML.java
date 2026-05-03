package TestNG;

import static org.testng.Assert.assertTrue;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParametersUsingXML {

		
		WebDriver driver;
		
		@BeforeClass	
		@Parameters("browser")
		public void openBrowser(String br)
		{
			switch(br)
			{
			case "chrome": driver = new ChromeDriver(); break;
			case "firefox": driver =new FirefoxDriver(); break;
			//Failing for Edge
			case "edge": driver = new EdgeDriver();break;
			default: System.out.println("Invalid Browser");return;
			}
			
			/*if(br=="chrome")
			{
				driver = new ChromeDriver();
			
			}
			else if(br=="edge")
			{
				driver = new EdgeDriver();
				
			}
			else
			{
				System.out.println("Incorrect Browser");
				return;
			}*/
			//driver = new ChromeDriver();
			
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			driver.get("https://www.sbisecurities.in/calculators/fd-calculator");
			driver.manage().window().maximize();
			Assert.assertTrue(true);
			
			
		}
		@Test(priority=1,dataProvider="dp")
		public void bankCalculator(String fdInvestment, String numOfYears, String intRate, String compFreq) throws InterruptedException
		{
			driver.findElement(By.xpath("//div[@class='input-group']//input[@id='input_fd_investment']")).clear();
			driver.findElement(By.xpath("//div[@class='input-group']//input[@id='input_fd_investment']")).sendKeys(fdInvestment);
			driver.findElement(By.xpath("//body/app-root/app-fd-calculator[@class='ng-star-inserted']/div[@class='container']/div[@class='col-md-12 pt-5 mt-5']/div[@class='row pdt-30']/div[@class='col-xl-9 col-lg-7 col-md-7']/div[@class='border']/form[@id='validForm']/div[@class='row mt-2 d-flex']/div[@class='form-group col-md-6 mb-3']/input[1]")).clear();
			driver.findElement(By.xpath("//body/app-root/app-fd-calculator[@class='ng-star-inserted']/div[@class='container']/div[@class='col-md-12 pt-5 mt-5']/div[@class='row pdt-30']/div[@class='col-xl-9 col-lg-7 col-md-7']/div[@class='border']/form[@id='validForm']/div[@class='row mt-2 d-flex']/div[@class='form-group col-md-6 mb-3']/input[1]")).sendKeys(numOfYears);
			driver.findElement(By.xpath("//input[@id='input_interest']")).clear();
			driver.findElement(By.xpath("//input[@id='input_interest']")).sendKeys(intRate);
			
			
			Select dd = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			dd.selectByVisibleText(compFreq);
			
			
			driver.findElement(By.xpath("//button[normalize-space()='Calculate']")).click();
			Assert.assertTrue(true);
			Thread.sleep(2000);
		}

		
		
		@DataProvider(name ="dp", indices= {0})
		public Object[][] dataProviderTest() {
			
			Object[][] data = { 
					
							{"2000","10","10","Monthly"},
							{"3000","10","10","Monthly"},
							{"4000","10","10","Monthly"},
							{"5000","10","10","Monthly"}
					
						   	};
			return data;
			
			
		}
		@AfterClass
		public void closeBrowser()
		{
			driver.close();
			Assert.assertTrue(true);
		}

	}


