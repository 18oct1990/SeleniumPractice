	package Selenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DataDrivenTestingExcel {
		
		public static void main(String[] args) throws InterruptedException, IOException {
			
			DataDrivenTestingExcel de= new DataDrivenTestingExcel();
			//de.readExcel();
			//de.writeExcel();
			de.writeExcelDynamic();
		
		}
			
			
			public void readExcel() throws IOException
			{
			
		
			//Reading data from excel
			
			//1) Open file
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\TestData.xlsx");
			//2) Open Workbook
			XSSFWorkbook book = new XSSFWorkbook(fis);
			//3) Open Sheet
			XSSFSheet sheet=book.getSheet("Sheet1");
			//4) Find number of Rows
			int rows =sheet.getLastRowNum();	
			//5) Find number of cells from any row
			int cells=sheet.getRow(1).getLastCellNum();
			//6) Iterate the row and cell by finding current Row and Current cell
			//Row count starts with 0 and cell count starts with 1
			
			for(int r=0;r<=rows;r++)
			{
				XSSFRow row =sheet.getRow(r);
				for(int c=0;c<cells;c++)
				{
					System.out.print(row.getCell(c).toString() +"\t"); 
				}
				System.out.println();
			}
			//7) close the workbook
			book.close();
			//8) Close the file
			fis.close();
			
			}	
			
		public void writeExcel() throws IOException
		{
			//Writing data into Excel
			//1) Create File
			FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\TestOutput.xlsx");
			//2) Create workbook
			XSSFWorkbook book = new XSSFWorkbook();
			//3) Create worksheet
			XSSFSheet sheet =book.createSheet("Sheet01");
			//4) Create Row
			XSSFRow row1=sheet.createRow(0);
			//5) Create Cell
			row1.createCell(0).setCellValue("Name");
			row1.createCell(1).setCellValue("Mobile");
			
			//6) Add workbook to file
			book.write(fos);
			//7) Close workbook
			book.close();
			//8) Close file
			fos.close();
		}
		
		public void writeExcelDynamic() throws IOException
		{
			//Writing data into Excel
			//1) Create File
			FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\TestOutput.xlsx");
			//2) Create workbook
			XSSFWorkbook book = new XSSFWorkbook();
			//3) Create worksheet
			XSSFSheet sheet =book.createSheet("Sheet01");
			
			//4) Take Row and cell size from user
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Number of rows");
			int noOfRows = sc.nextInt();
			
			System.out.println("Enter Number of cells");
			int noOfCells = sc.nextInt();
			
			
			//5) Take data from user and add it in excel using for loop
			
			for(int r=0; r<=noOfRows; r++)
			{
				XSSFRow row =sheet.createRow(r);
				for(int c=0; c<noOfCells; c++)
				{
					XSSFCell cell =row.createCell(c);
					cell.setCellValue(sc.next());
				}
			}
			//6) Add workbook to file
			book.write(fos);
			//7) Close workbook
			book.close();
			//8) Close file
			fos.close();
		}
			
		}
