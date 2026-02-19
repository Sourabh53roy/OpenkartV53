package tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import jdk.internal.org.jline.utils.Log;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void testValidLogin() {
		LoginPage loginpage = new LoginPage(driver);
		Log.info("-------Updating username and password-------");
		loginpage.enterUsername("admin@yourstore.com");
		loginpage.enterPassword("admin");
		Log.info("----Click on signin-----------");
		loginpage.clickLogin();
		
		System.out.println("Title of the page is :" + driver.getTitle());
		AssertJUnit.assertEquals( driver.getTitle(),"Just a moment...");
	}

}
