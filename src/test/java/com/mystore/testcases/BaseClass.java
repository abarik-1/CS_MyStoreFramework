package com.mystore.testcases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import com.mystore.utilities.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	ReadConfig readconfig = new ReadConfig();
	
	String url = readconfig.getBaseUrl();
	String browser = readconfig.getBrowser();
	
	public static WebDriver driver;
	public static Logger logger;
	
	public void implicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }
	
	@BeforeClass
	public void setup() {
		switch(browser.toLowerCase()) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;
		
		case "msedge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
		
		default:
			driver = null;
			break;
		}
	implicitWait(10);
	driver.manage().window().maximize();
	
	//login
	logger = LogManager.getLogger("MyStoreV1");

			//open url
			driver.get(url);
			logger.info("URL Opened");
			
	}
	//user method to capture screen shot
			public void captureScreenShot(WebDriver driver,String testName) throws IOException
			{
				//step1: convert webdriver object to TakesScreenshot interface
				TakesScreenshot screenshot = ((TakesScreenshot)driver);
				
				//step2: call getScreenshotAs method to create image file
				
				File src = screenshot.getScreenshotAs(OutputType.FILE);
				
				File dest = new File(System.getProperty("user.dir") + "//Screenshots//" + testName + ".png");
			
				//step3: copy image file to destination
				FileUtils.copyFile(src, dest);
			}
	@AfterClass
	public void tearDown() {
		driver.close();
		driver.quit();
	}
	
	

}
