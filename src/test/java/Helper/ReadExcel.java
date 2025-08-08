package Helper;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel
{
	FileInputStream fis;
	XSSFWorkbook wb;
	XSSFSheet sh;
	
	public ReadExcel()
	{
	try {
		 fis= new FileInputStream(".\\src\\test\\resources\\TestData\\login.xlsx");
	wb= new  XSSFWorkbook(fis);
	} catch (IOException e) 
	{		
		e.printStackTrace();
	}
	}
	
	public String getData(int sheetno , int row , int col)
	{
		sh= wb.getSheetAt(sheetno);
		String value = sh.getRow(row).getCell(col).getStringCellValue();
		return value;
	}
	
	public int getRowCnt(int sheetno)
	{
		sh= wb.getSheetAt(sheetno);
		int row= sh.getLastRowNum();
		return row;
	}
	public short getColCnt(int sheetno)
	{
		sh= wb.getSheetAt(sheetno);
		short col= sh.getRow(0).getLastCellNum();
		return col;
	}
	
}
