package xml;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.xml.sax.SAXException;

public class Repo 
{
	@Test(dataProvider="info2")
	public void sample(String name, String cost, String count)
	{
		System.out.println(name+ " "+cost+ " "+count);
	}
	
	@DataProvider
	  public Object[][] info2() throws ParserConfigurationException, SAXException, IOException 
	  {
		String[][] data=new String[1][3]; 
		XMLDemo obj= new XMLDemo();
		data=obj.xmlRead(".\\src\\test\\java\\xml\\prod.xml");
			
		return data;
	  }
	
	
	
}
