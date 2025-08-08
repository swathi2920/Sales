package Pojo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;

import Utility.JsonReader;

public class AmazonPage {

	
WebDriver  driver;
	
	@BeforeMethod
	
	public void setup()
	{
		   driver=new ChromeDriver();
		   driver.get("https://www.amazon.in/");
		
	}
	
	
  @Test(priority=1,dataProvider="info2")
  public void verfyProducts(Product p) 
  {
	 		
	  driver.findElement(By.id("twotabsearchtextbox")).sendKeys(p.getSearch(),Keys.ENTER);
		
		List<WebElement> allele= driver.findElements(By.xpath("//div[@id='brandsRefinements']/ul/span/span"));
		
		System.out.println("Count of Brands : "+ allele.size());
		 Assert.assertEquals(allele.size(), p.getBrandCount());
	 
  }
  @DataProvider
  public Object[][] info2() 
  {
	  
	 return  JsonReader.getJsonData(".\\src\\test\\resources\\TestData\\sample.json", 
			 new TypeReference<List<Product>>() 
	  {	});
   
  }
}
