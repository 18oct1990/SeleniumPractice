package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	
	public static void main(String[]args) throws IOException
	{
		DataProviders dp=new DataProviders();
		String excelData[][]=dp.getLoginData();
		
		//Fetch data from 2D Array
		/*for(int r=0; r<=1; r++)
		{
			for(int c=0; c<=2; c++)
			{
				System.out.print(excelData[r][c]);
			}
			
			System.out.println();
		}*/
		
	
	}
	@DataProvider(name="LoginData")
	public String[][] getLoginData() throws IOException
	{
		// Create ExcelUtils object for calling methods
		ExcelUtils eu = new ExcelUtils();
		
		int rowCount =eu.getRowCount(".//testData//LoginCredentials.xlsx", "sheet1");
		//System.out.println(rowCount);
		int cellCount =eu.getCellCount(".//testData//LoginCredentials.xlsx", "sheet1");
		//System.out.println(cellCount);
		
		// Create 2D Array to store data from Excel
		String loginData[][]= new String [rowCount][cellCount];
		
		for(int r=1; r<=rowCount; r++)
		{
			for(int c=0; c<cellCount; c++)
			{
				loginData[r-1][c] =eu.getCellData(".//testData//LoginCredentials.xlsx", "sheet1", r, c);
			}
			
			
		}
		
		return loginData; //returning two dimensional array
	
		
	}
	

}
