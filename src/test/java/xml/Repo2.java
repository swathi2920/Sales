package xml;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.xml.sax.SAXException;

public class Repo2 
{
	@Test(dataProvider="info2")
	public void sample(String name)
	{
		System.out.println(name);
	}
	
	@DataProvider
	  public String[] info2() throws ParserConfigurationException, SAXException, IOException 
	  {
		String[] data=new String[3]; 
		XMLDemo2 obj= new XMLDemo2();
		data=obj.xmlRead(".\\src\\test\\java\\xml\\prod.xml");
			
		return data;
	  }
	
	
	
}
