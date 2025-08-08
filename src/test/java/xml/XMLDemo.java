package xml;

import java.io.File;
import java.io.IOException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;


public class XMLDemo {
	
	
	public String[][] xmlRead(String fname) throws ParserConfigurationException, IOException, SAXException
	{
		String[][] data =new String[1][3] ;
		File f= new File(fname);
		DocumentBuilderFactory df=  DocumentBuilderFactory.newInstance();
		DocumentBuilder db= df.newDocumentBuilder();
		Document doc= db.parse(f);
		
	doc.getDocumentElement();
	
		NodeList nl=doc.getElementsByTagName("Brand");
		
		for(int i=0; i< nl.getLength(); i++)
		{
			Node n= nl.item(i);
			System.out.println(n.getNodeName());
			
			if(n.getNodeType() == Node.ELEMENT_NODE)
			{
				Element e = (Element)n; 
				System.out.println(e);
				data[0][0]= e.getElementsByTagName("name").item(0).getTextContent();
				System.out.println(data[0][0]);
				data[0][1]= e.getElementsByTagName("cost").item(0).getTextContent();
				System.out.println(data[0][1]);
				data[0][2]= e.getElementsByTagName("item-count").item(0).getTextContent();
				System.out.println(data[0][2]);
			}
		}
		return data;
	}

}
