package org.yesterday.utilities;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.yesterday.base.TestBase;

public class Utility extends TestBase {

	public Utility() throws IOException {
		super();
	}

	
	public static void winMax() {
		driver.manage().window().maximize();
	}
	
	public static void winMin() {
		driver.manage().window().minimize();
	}
	
	public static void implicitWait(int seconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	} 
	
	public static void explicitWait(int seconds, String xpath) {
		 Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
	}
	
	
	public static void windowQuit() {
		driver.quit();
	}

	public static void windowClose() {
		driver.close();
	}
}
