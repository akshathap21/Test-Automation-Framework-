package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.BrowserUtility;

public class AccountPage extends BrowserUtility{

	private static final By USER_NAME_LOCATOR = By.xpath("//a[@title='View my customer account']/span");
	public AccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	public String getUserName() throws InterruptedException {
		Thread.sleep(2000);
		return getVisibleText(USER_NAME_LOCATOR);
		
	}

	
}
