package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected WebDriver driver;
	public Logger Log;
	
	@BeforeMethod
	public void setUp() {
		Log = LogManager.getLogger(this.getClass());
		
		Log.info("--------Setting up Webdriver-------");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Log.info("--------Navigate to webpage----------");
		driver.get("https://admin-demo.nopcommerce.com/login");
		
	}
	@AfterMethod
	public void tearDown() {
		if(driver != null) {
			Log.info("--------CLosing the Webpage--------");
			driver.quit();
		}
	}
}
