package com.mystore.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class mainPage {
	
	// 1. create object of driver
	WebDriver ldriver;

	public mainPage(WebDriver rdriver) {
		ldriver = rdriver;

		PageFactory.initElements(rdriver, this);
	}
	
	//2. Identify web elements
	@FindBy(id = "username") WebElement name;
	
	//3. Identify action on web element
	public void enterName() {
		name.click();
		name.sendKeys("student");
	}
	
	@FindBy(id = "password") WebElement pass;
	public void enterPassword() {
		pass.click();
		pass.sendKeys("Password123");
	}
	
	@FindBy(id = "submit") WebElement submit;
	public void clickSubmit() {
		submit.click();
	}
	
	

}
