package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter  sparkReporter;
	public ExtentReports  extent;
	public ExtentTest  test;
	
	public void onStart(ITestContext testContext)
	{
		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt = new Date();
		String currentDateTimestamp =df.format(dt);
		
		String repName= "Test-Report-"+ currentDateTimestamp + ".html";
		
		sparkReporter = new ExtentSparkReporter(".\\reports\\"+repName);
	    extent = new ExtentReports();
	    extent.attachReporter(sparkReporter);	
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test= extent.createTest(result.getTestClass().getName());
		test.log(Status.PASS,result.getName()+"got successfully executed");
	}
	
	public void onTestFailure(ITestResult result)
	{
		test= extent.createTest(result.getTestClass().getName());
		test.log(Status.FAIL,result.getName()+"got failed");
		
		String imgPath = new BaseClass().captureScreenshot(result.getName());
		test.addScreenCaptureFromPath(imgPath);
	}
	
	public void onFinish(ITestContext testContext)
	{
		extent.flush();
		
		// Code to open the report directly after execution
		//code to mail the report automatically after the execution - Dependencies need to be added
	}

}
