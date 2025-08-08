package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Helper.ReadExcel;
import Helper.screenCapture;
import TestScripts.HomePage;

public class VerifyHomePage 
{
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		 driver= new ChromeDriver();
		  driver.get("https://www.facebook.com/");
	}
		
  @Test(dataProvider="info")
  public void login(String user, String pass) 
  {
	  Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
	//  HomePage home= new HomePage(driver);
	  
	  HomePage home = PageFactory.initElements(driver, HomePage.class);
	  
	  home.getLogin(user,pass);
	  Assert.assertEquals("user1", "user1");
  }
  
  @DataProvider
  public Object[][] info() 
  {
	  ReadExcel ex= new ReadExcel();
	 int row= ex.getRowCnt(0);
	 short col= ex.getColCnt(0);
	 System.out.println(row + "  "+ col);
	 
	  
    Object[][] obj= new Object[row+1][col];
    
    for(int r=0 ; r<=row ; r++)
    {
    	for(int c=0 ; c<col; c++ )
    	{
    		obj[r][c] =ex.getData(0, r, c);
    	}
    }
	return obj;
    	
  }
  
  @Test
  public void recoverPwd() 
  {
	  Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
	  HomePage home = PageFactory.initElements(driver, HomePage.class);
 
	  home.getPwdRecovery();
	  Assert.assertEquals("aaa","bbb");
  }
  
  @AfterMethod
  public void tearDown(ITestResult r)
  {
	  int actualstatus= r.getStatus();
	  int expectSataus=ITestResult.FAILURE;
	  
	  if(actualstatus == expectSataus)
	  {
	  screenCapture.screen(driver);
	  }
	  else
	  {
		  driver.close();
	  }
  }
  
}
