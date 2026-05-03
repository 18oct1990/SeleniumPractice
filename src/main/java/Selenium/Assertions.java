package Selenium;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertions {

	@Test
	public void hardAssertion() {
		// Assertion for all types of data types
		Assert.assertEquals("String","String");
	}
	
	@Test
	public void softAssertion()
	
	{
		SoftAssert sa= new SoftAssert(); // Soft Assertions methods need to be accessed via object
		sa.assertEquals("String","String1");
		sa.assertAll(); //Mandatory for soft Assertions
		
	}

}
