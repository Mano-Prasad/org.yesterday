package org.yesterday.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.yesterday.utilities.Utility;

public class TestBase {

	public static WebDriver driver;
	
	File f;
	FileInputStream fis;
	public Properties pro;
	
	public TestBase() throws IOException {
		f = new File(".\\src\\main\\java\\org\\yesterday\\config\\config.properties");
		fis = new FileInputStream(f);
		pro = new Properties();
		pro.load(fis);
	}
	
	public void initBrowser() {
         String browser = pro.getProperty("browserName");
         
         ChromeOptions options = new ChromeOptions();
         Map<String, Object> prefs = new HashMap<>();
         prefs.put("profile.password_manager_leak_detection", false);
         options.setExperimentalOption("prefs", prefs);

         // --- 🧹 Extra flags to block Chrome popups and alerts ---
         options.addArguments("--disable-save-password-bubble");
        
         if(browser.equalsIgnoreCase("Chrome")) {
            driver = new ChromeDriver(options);
         }
         else if(browser.equalsIgnoreCase("Edge")) {
        	 driver = new EdgeDriver();
         }
         
         else if(browser.equalsIgnoreCase("Firefox")) {
        	 driver = new FirefoxDriver();
        	 }
         
         
         driver.get(pro.getProperty("appUrl"));
         Utility.implicitWait(30);
}
}