package KeywordFW;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GenericActions 
{
	public static WebDriver driver;
	public GenericActions() {};
	public GenericActions(WebDriver driver)
	{
		this.driver= driver;
	}
	
	
	
	public  void toOpenBrowser()
	{
		driver= new ChromeDriver();
	}
	
	public  void toNavigateTo(String url)
	{
		driver.get(url);
	}
	
	public  void toClick(String element,WebDriver driver) throws Exception
	{
		ProvideEle.getWebElementRef(element,driver).click();
		
	}
	
	public  void toSend(String element,String data,WebDriver driver) throws Exception
	{
		ProvideEle.getWebElementRef(element,driver).sendKeys(data);
	}
}
