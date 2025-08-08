package P1;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class GridDemo {

	public static void main(String[] args) throws MalformedURLException 
	{
		ChromeOptions co= new ChromeOptions();
		//co.setCapability("browserVersion", "124.0.6367.210");
		co.setCapability("browserName", "chrome");
	
	// WebDriver  driver = new ChromeDriver();
		
	String hub = "http://192.168.0.104:4444";
	
	
	//WebDriver driver = new RemoteWebDriver(new URL("http://gridUrl:4444"),co);
	WebDriver driver = new RemoteWebDriver(new URL(hub),co);
	driver.get("http://www.google.com");
	System.out.println(driver.getTitle());


	}

}
