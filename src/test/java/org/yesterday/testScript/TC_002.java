package org.yesterday.testScript;

import java.io.IOException;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.yesterday.base.TestBase;
import org.yesterday.pages.LoginPage;
import org.yesterday.utilities.ExcelUtil;
import org.yesterday.utilities.Utility;

public class TC_002 extends TestBase{

	public TC_002() throws IOException {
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
	
	
	@Test(dataProvider = "Kaka")
	public void validateLogins(String userName, String password) {
		lp.input_username_textBox.sendKeys(userName);
		lp.input_password_textBox.sendKeys(password);
		lp.button_Login.click();
		lp.button_OpenMenu.click();
		lp.a_Logout.click();
	}
	
	@DataProvider(name = "Kaka")
	public Object[][] getD() throws IOException {
		
		ExcelUtil excelUtil = new ExcelUtil(".\\src\\main\\java\\org\\yesterday\\excel\\Demo.xlsx", "Sheet4");

		int rowCount = excelUtil.rowCount();
		int columnCount = excelUtil.columnCount();
		
		Object [][] obj = new Object[rowCount][columnCount];
		
		for(int i=0; i< rowCount; i++) {
			for(int j=0; j<columnCount; j++) {
				obj[i][j] = excelUtil.getData(i, j);
			}
		}
		return obj;
	}
	
	
}
