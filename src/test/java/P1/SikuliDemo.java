package P1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class SikuliDemo {

	public static void main(String[] args) throws FindFailed
	{
	
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");

		Screen s= new Screen();
		
		//Pattern punm= new Pattern("C:\\Users\\Achala\\OneDrive\\Desktop\\Sikuli Images\\unm1.png");
		Pattern ppwd= new Pattern("C:\\Users\\Achala\\OneDrive\\Desktop\\Sikuli Images\\pwd.png");
		Pattern plog= new Pattern("C:\\Users\\Achala\\OneDrive\\Desktop\\Sikuli Images\\log.png");
		
		//s.type(punm, "aaa");
		s.type(ppwd, "tesr");
		s.click(plog);


	}

}
