package TestNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class Listener implements ITestListener {

	
	public void onStart(ITestContext context)
	{
		System.out.println("Listener before test");
	}
	
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("Test is passed");

	}

}
