package KeywordFW;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.File;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadDetails  
{
	FileInputStream fis;
  XSSFWorkbook wb;
  XSSFSheet sh;
  WebDriver driver;
  
  GenericActions obj= new GenericActions(driver);
  // constructor
  public ReadDetails(WebDriver driver)
  {
	  this.driver= driver;
	//  driver=new ChromeDriver();	
	  try {
		fis= new FileInputStream(new File(".\\src\\test\\java\\KeywordFW\\Keyword.xlsx"));
	wb= new XSSFWorkbook(fis);
	  
	  } catch (IOException e) 
	  {	
		e.printStackTrace();
	}
  }
  
  //------------------
  
  public void getExcelData() throws Exception
  {
	  GenericActions obj= new GenericActions(driver);
	  
	  sh= wb.getSheetAt(0);
	  int row= sh.getLastRowNum();
	  System.out.println(row);
	  for(int r=1; r<=row; r++)
	  {
		  String element= sh.getRow(r).getCell(1).getStringCellValue();
		  String keyword= sh.getRow(r).getCell(2).getStringCellValue();
		  String data= sh.getRow(r).getCell(3)!= null ? sh.getRow(r).getCell(3).getStringCellValue() : "";
		  
		  switch(keyword)
			{
			case "Browser":
				obj.toOpenBrowser();
				break;
			case "Navigate":
				obj.toNavigateTo(data);
				break;
			case "Type":
				obj.toSend(element,data,driver);
				break;
			case "Click":
				obj.toClick(element,driver);
				break;
			
			}
	  }
  }
  
//  public static void main(String[] args) throws Exception {
//	  ReadDetails ref= new ReadDetails();
//	  ref.getExcelData();
//	  }
}
