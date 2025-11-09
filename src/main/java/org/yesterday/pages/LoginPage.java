package org.yesterday.pages;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.yesterday.base.TestBase;

public class LoginPage extends TestBase{

	public LoginPage() throws IOException {
		super();
	PageFactory.initElements(driver, this);
	}

    @FindBy(name = "user-name")
	public WebElement input_username_textBox;
	
	@FindBy(name = "password")
	public WebElement input_password_textBox;
	
	@FindBy(name= "login-button")
	public WebElement button_Login;
	
	@FindBy(xpath="//button[contains(text(),'Open')]")
	public WebElement button_OpenMenu;
	
	@FindBy(xpath="//a[starts-with(text(),'Lo')]")
	public WebElement a_Logout;
	
	
	public String verifyTitle() {
		return driver.getTitle();
	}
	
	public String verifyURL() {
		return driver.getCurrentUrl();
	}
	
	public String validateLogin() {
     input_username_textBox.sendKeys(pro.getProperty("userName"));
     input_password_textBox.sendKeys(pro.getProperty("password"));
     button_Login.click();
     String title = verifyTitle();
     button_OpenMenu.click();
     a_Logout.click();
     return title;
}
	
	
}
