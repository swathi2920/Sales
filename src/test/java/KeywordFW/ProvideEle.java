package KeywordFW;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class ProvideEle {
	FileInputStream fis;
	File f;
	Properties prop;
	static WebDriver driver;
	
	private ProvideEle() throws FileNotFoundException
	{
		 f= new File(".\\src\\test\\java\\KeywordFW\\locator.properties");
			fis = new FileInputStream(f);
			prop= new Properties();
		
	}
	
	

	//method1-- read the propetrs file --- return id:email
	public String getPropertyRef(String key)
	{
		String value = null;
		try {			 
			prop.load(fis);
			 value= prop.getProperty(key);
		} catch (IOException e) {
		e.printStackTrace();
		}
		return value;    // id:email
	}
	//method2--- find the weblements --- return webelemnt
	public static WebElement getWebElementRef(String element ,WebDriver driver) throws Exception
	{
		
		WebElement ele = null;
		ProvideEle obj= new ProvideEle();
		String value= obj.getPropertyRef(element); // id:email
		String[] info= value.split(":"); // info[0]=id , info[1]=email
		switch(info[0])
		{
		case "id":			
			ele=driver.findElement(By.id(info[1]));
			break;
		case "name":
			ele=driver.findElement(By.name(info[1]));
			break;
		case "xpath":
			ele=driver.findElement(By.xpath(info[1]));
			break;
		case "linkText":
			ele=driver.findElement(By.linkText(info[1]));
			break;
		case "className":
			ele=driver.findElement(By.className(info[1]));
			break;
			
			default :
					
				throw new Exception(" Known Browser identified...");
		}
		return ele;
	
	}

}
