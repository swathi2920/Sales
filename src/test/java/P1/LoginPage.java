package P1;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginPage {

	private WebDriver driver;	
	public static String baseUrl = "https://webapps.tekstac.com/SeleniumApp1/SmartUniversity/login.html";
	
	// Initialize a static logger instance for the LoginPage class using Log4j2
	private static final Logger logger = LogManager.getLogger(LoginPage.class);
	
	
	public WebDriver createDriver() {
		
	     try {
            driver = new ChromeDriver();
            driver.get(baseUrl);
            logger.info("Driver created and navigated to base URL: " + baseUrl);
            driver.manage().window().maximize();
            
        } catch (Exception e) {
        	logger.error( "Failed to create driver and navigate to URL", e);
            e.printStackTrace();
        }
        return driver;
	}
	
	// Method to set the Username field
	public void setUsername() {
		// Locate the username field by its ID and enter the value "admin"
		// Log an error message if locating the username field fails
		try{
		driver.findElement(By.id("username")).sendKeys("admin");
		}
		catch(Exception e)
		{
			logger.error( "Failed to locate Username", e);
            e.printStackTrace();
		}
	}
	
	// Method to set the Password field
	public void setPassword() {
	// Locate the password field by its ID and enter the value "admin#123"
	// Log an error message if locating the password field fails
	try{
	driver.findElement(By.id("password")).sendKeys("admin#123");
	}
	catch(Exception e)
		{
			logger.error( "Failed to locate Password", e);
            e.printStackTrace();
		}
	}
	
	// Method to set the Captcha field
	public void solveCaptcha() {
	// Identify and retrieve the WebElement corresponding to the captcha code generated
	// Set the retrieved captcha code into the input field
	// Log an error message if locating the captcha field fails
	try{
	String captchaCode=driver.findElement(By.id("result")).getText();
//	Thread.sleep(3000);
	driver.findElement(By.id("captcha")).sendKeys(captchaCode);
	}
	catch(Exception e)
		{	 	  	      	 	    	   	 	       	 	
			logger.error( "Failed to locate Captcha", e);
            e.printStackTrace();
		}
	
	}
	
	// Method to set the Submit button field
	public void submitLogin() {
	// Identify and click the WebElement corresponding to the Submit button
	// Log an error message if locating the Submit button fails
	try{
	driver.findElement(By.id("submit")).click();
	}
		catch(Exception e)
		{
			logger.error( "Failed to locate Captcha", e);
            e.printStackTrace();
		}
	}
	
	// Method to handle the alert
	public String alertHandle() throws Throwable
	{
		 // Switch to the alert
		 // Get the text from the alert
		 // Accept the alert (click OK)
		 // Log the alert text
		 // Log an error message if no alert is present
		 // Return the text from the alert
		 String alertText=null;
		 try{
		 Alert alert = driver.switchTo().alert();
		 alertText = alert.getText();
		 alert.accept();
		 }
		 catch (NoAlertPresentException e) {
			logger.error( "Failed to locate Captcha: No alert present", e);
	        e.printStackTrace();
	    }	 	  	      	 	    	   	 	       	 	
		catch(Exception e)
		{
			logger.error( "An unexpected error occurred in handling alert", e);
            e.printStackTrace();
		}
		 return alertText;
	
	}
	
public static void main(String[] args) throws Exception
{
    Configurator.initialize(null, "CustomizedLog/src/main/resources/log4j2.xml"); //Do not remove the line
	LoginPage registerObj = new LoginPage();
	
	WebDriver driver = registerObj.createDriver();
	registerObj.setUsername();
	registerObj.setPassword();
	registerObj.solveCaptcha();
	registerObj.submitLogin();
	try {
		registerObj.alertHandle();
	} catch (Throwable e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}	            
	

}
	
}