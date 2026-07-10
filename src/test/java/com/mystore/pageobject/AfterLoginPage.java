package com.mystore.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.*;

public class AfterLoginPage {

	WebDriver ldriver;
	
	public AfterLoginPage(WebDriver rdriver) {
		ldriver = rdriver;

		PageFactory.initElements(rdriver, this);
	}
	
	public void pageURL() {
		String URL = ldriver.getCurrentUrl();
		System.out.println("After login the URL is:"+" "+URL);
	}
	
	public void getText() {
		String actualText = ldriver.findElement(By.tagName("strong")).getText();

		if(actualText.equals("Congratulations student. You successfully logged in!")) {
		    System.out.println("Text is present");
		} else {
		    System.out.println("Text is not present");
		    Assert.fail("FAIL");
		}	
	}
	
	public void verifyLogin() {
		WebElement logoutBtn = ldriver.findElement(By.linkText("Log out"));

		if(logoutBtn.isDisplayed()) {
		    System.out.println("Logout button is present");
		} else {
		    System.out.println("Logout button is not present");
		    Assert.fail("FAIL");
		}
	}
}
