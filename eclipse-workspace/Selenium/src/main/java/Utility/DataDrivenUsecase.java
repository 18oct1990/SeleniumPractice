package Utility;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataDrivenUsecase {

	public static void main(String[]args) throws IOException, InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.sbisecurities.in/calculators/fd-calculator");
		driver.manage().window().maximize();
		
		String fileLocation = System.getProperty("user.dir")+"\\TestData\\CalculatorTestData.xlsx";
		
		
		//1) Find row count using existing util
		int rowCount=ExcelUtils.getRowCount(fileLocation, "Sheet1");
		
		//2) Read data from excel
		for(int r=1;r<=rowCount;r++)
		{
			String fdInvestment =ExcelUtils.getCellData(fileLocation, "Sheet1", r,0);
			String numOfYears =ExcelUtils.getCellData(fileLocation, "Sheet1", r,1);
			String intRate =ExcelUtils.getCellData(fileLocation, "Sheet1", r,2);
			String compFreq =ExcelUtils.getCellData(fileLocation, "Sheet1", r,3);
			String expRet =ExcelUtils.getCellData(fileLocation, "Sheet1", r,4);
			
		//3) Pass data into application
			driver.findElement(By.xpath("//div[@class='input-group']//input[@id='input_fd_investment']")).clear();
			driver.findElement(By.xpath("//div[@class='input-group']//input[@id='input_fd_investment']")).sendKeys(fdInvestment);
			driver.findElement(By.xpath("//body/app-root/app-fd-calculator[@class='ng-star-inserted']/div[@class='container']/div[@class='col-md-12 pt-5 mt-5']/div[@class='row pdt-30']/div[@class='col-xl-9 col-lg-7 col-md-7']/div[@class='border']/form[@id='validForm']/div[@class='row mt-2 d-flex']/div[@class='form-group col-md-6 mb-3']/input[1]")).clear();
			driver.findElement(By.xpath("//body/app-root/app-fd-calculator[@class='ng-star-inserted']/div[@class='container']/div[@class='col-md-12 pt-5 mt-5']/div[@class='row pdt-30']/div[@class='col-xl-9 col-lg-7 col-md-7']/div[@class='border']/form[@id='validForm']/div[@class='row mt-2 d-flex']/div[@class='form-group col-md-6 mb-3']/input[1]")).sendKeys(numOfYears);
			driver.findElement(By.xpath("//input[@id='input_interest']")).clear();
			driver.findElement(By.xpath("//input[@id='input_interest']")).sendKeys(intRate);
			
			
			Select dd = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			dd.selectByVisibleText(compFreq);
			
			
			driver.findElement(By.xpath("//button[normalize-space()='Calculate']")).click();
			
		//4) Compare results
			
			String actualRet=driver.findElement(By.xpath("//div[@id='lumpsum_return']//p[3]//span")).getText();
			Double actualRetConv = Double.parseDouble(actualRet.replace("₹", "").replace(",", "").trim());
			System.out.println(actualRet);
			System.out.println(expRet);
			System.out.println(Double.parseDouble(expRet));
			System.out.println(actualRetConv);
			
			if (Double.parseDouble(expRet)==actualRetConv)
			{
				System.out.println("Pass");
				ExcelUtils.putCellData(fileLocation, "Sheet1", r,6,"Pass");
				
			}
			else
			{
				System.out.println("Fail");
				ExcelUtils.putCellData(fileLocation, "Sheet1", r,6,"Fail");
			}
			
	
		}
		driver.close();
		
		
		
	}	

}
