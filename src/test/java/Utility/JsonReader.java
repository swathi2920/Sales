package Utility;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonReader 
{

	public static <T> Object[][] getJsonData(String filePath ,TypeReference<List<T>> trpeRef)
	{
		Object[][] value = null;
		ObjectMapper map= new ObjectMapper();
		try {
			List<T> data= map.readValue(new File(filePath),trpeRef);
			 value= new Object[data.size()][1];
			
			for(int r=0; r<data.size() ;r++)
			{
				value[r][0]=data.get(r);
			}
			
		} catch (IOException e) 
		{			
			e.printStackTrace();
		}
		return value;
	}
}
