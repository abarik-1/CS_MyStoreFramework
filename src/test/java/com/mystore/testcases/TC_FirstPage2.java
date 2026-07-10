package com.mystore.testcases;

import java.time.Duration;

import org.testng.annotations.Test;

import com.mystore.pageobject.AfterLoginPage;
import com.mystore.pageobject.mainPage;

public class TC_FirstPage2 extends BaseClass{
	
	@Test
	public void enterName() {
		
		//click on name
		mainPage pg = new mainPage(driver);
		pg.enterName();
		implicitWait(10);
		logger.info("UserName is entered");
		pg.enterPassword();
		implicitWait(10);
		logger.info("Password is entered");
		pg.clickSubmit();
		logger.info("Button is clicked");
		
		//nextpage
		AfterLoginPage pg1 = new AfterLoginPage(driver);
		pg1.pageURL();
		logger.info("URL is fetched");
		pg1.getText();
		logger.info("The message is checked");
		pg1.verifyLogin();
		logger.info("Verified log out button");
		}

}
