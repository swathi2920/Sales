package TestScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage 
{
	//WebDriver driver;
	//all the page webelemnets locators + respective methods
	//WebElement ele= driver.findElement(By.name("email"));
	
//	By unm= By.id("email");
//	By pwd= By.name("pass");
//	By log = By.xpath("//button[@name=\"login\"]");
//	By forget= By.linkText("Forgotten password?");
	
	@FindBy(id="email") WebElement unm;
	@FindBy(name="pass")WebElement pwd;
	@FindBy(xpath="//button[@name=\"login\"]") WebElement log;
	@FindBy(linkText="Forgotten password?") WebElement forget;
	
	
//	public HomePage(WebDriver driver)
//	{
//		this.driver = driver;
//	}
	
	public void getLogin(String user, String pass)
	{
		//driver.findElement(unm).sendKeys(user);
		unm.sendKeys(user);
		pwd.sendKeys(pass);
		log.click();
	}
	public void getPwd(String pass)
	{		
		pwd.sendKeys(pass);
	}
	
	public void getPwdRecovery()
	{
		forget.click();
	}
	public void account()
	{
		
	}
}
