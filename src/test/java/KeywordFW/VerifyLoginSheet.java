package KeywordFW;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class VerifyLoginSheet 
{
	WebDriver  driver;
	
	@BeforeMethod
	
	public void setup()
	{
		   driver=new ChromeDriver();	
			
	}
  @Test
  public void login() throws Exception
  {
	  ReadDetails  obj= new ReadDetails(driver);
	  obj.getExcelData();
  }
}
