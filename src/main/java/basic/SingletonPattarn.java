package basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingletonPattarn {

	    // Step 1: Static variable (single instance)
	    private static WebDriver driver;

	    // Step 2: Private constructor
	    private SingletonPattarn() {}

	    // Step 3: Public static method
	    public static WebDriver getDriver() {
	        if (driver == null) {
	            driver = new ChromeDriver();
	        }
	        return driver;
	    }

	    // Optional: Quit browser
	    public static void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null;
	        }
	    }
}
