package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	
	public  int getRowCount(String fileLocation, String sheetName) throws IOException
	{
		FileInputStream fis =new FileInputStream(fileLocation);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet =book.getSheet(sheetName);
		int rowCount =sheet.getLastRowNum();
		book.close();
		fis.close();
		
		return rowCount;
		
	}
	
	public int getCellCount(String fileLocation, String sheetName) throws IOException
	{
		FileInputStream fis = new FileInputStream(fileLocation);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet =book.getSheet(sheetName);
		XSSFRow row =sheet.getRow(1);
		int cellCount =row.getLastCellNum();
		return cellCount;
	}
	
	public  String getCellData(String fileLocation, String sheetName, int rowNum, int colNum) throws IOException
	{
		FileInputStream fis =new FileInputStream(fileLocation);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet =book.getSheet(sheetName);
		XSSFRow row =sheet.getRow(rowNum);
		XSSFCell cell= row.getCell(colNum);
		
		String data =cell.toString();
		book.close();
		fis.close();
		
		return data;
						
	}
	public  void putCellData(String fileLocation, String sheetName, int rowNum, int cellNum, String data) throws IOException
	{
		FileInputStream fis =new FileInputStream(fileLocation);
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet =book.getSheet(sheetName);
		XSSFRow row =sheet.getRow(rowNum);
		
		XSSFCell cellNumber=row.createCell(cellNum);
		cellNumber.setCellValue(data);
		FileOutputStream fos = new FileOutputStream(fileLocation);
		book.write(fos);
		book.close();
		fis.close();
		fos.close();
				
	}
	
	
	

}
