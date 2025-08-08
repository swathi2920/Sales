package Helper;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class screenCapture 
{
	
	public static void screen(WebDriver driver)
	{	
	try {
		
		Date d= new Date();
		DateFormat df= new SimpleDateFormat("yyyy-MM-dd hh-mm-ss");
		String time= df.format(d);
		
		File x= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(x, new File("C:\\Users\\Achala\\eclipse-workspace\\Sales\\Reports\\Img"+time+".png"));
	} catch (IOException e) 
	{		
		e.printStackTrace();
	}
	
	
	}
}
