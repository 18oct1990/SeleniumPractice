
package Selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;

public class ReadProperties {

	public static void main(String[]args) throws IOException
	{
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\Property.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		prop.getProperty("url");
		System.out.println(prop.getProperty("URL"));
		
		Collection<Object> values =prop.values();
		System.out.println(values);
		
		fis.close();
		
	}

}
