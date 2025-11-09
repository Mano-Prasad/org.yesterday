package org.yesterday.testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.yesterday.base.TestBase;
import org.yesterday.pages.LoginPage;
import org.yesterday.utilities.Utility;

public class TC_001 extends TestBase {

	public TC_001() throws IOException {
		super();
	}

	LoginPage lp;

	@BeforeTest
	public void setUp() throws IOException {
		initBrowser();
		lp = new LoginPage();
	}

	@AfterTest
	public void tearDown() {
		Utility.windowQuit();
	}
	
	@Test(priority = 1)
	public void validateTitle() {
		Assert.assertEquals(lp.verifyTitle(), "Swag Labs");
	}

	@Test(priority = 2)
	public void validateUrl() {
		Assert.assertEquals(lp.verifyURL(), "https://www.saucedemo.com/");
	}

	@Test(priority = 3)
    public void validLoginCredentials() {
    	 String title = lp.validateLogin();
    	Assert.assertEquals(title, "Swag Labs");
    }

}
