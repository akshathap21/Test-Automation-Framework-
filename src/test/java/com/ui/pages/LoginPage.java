package com.ui.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.BrowserUtility;
import com.utility.LoggerUtility;

public class LoginPage extends BrowserUtility {
	Logger logger = LoggerUtility.getLogger(this.getClass());

	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	private final By EMAIL_TEXT_BOX_LOCATOR = By.id("email");
	private final By PSWD_TEXT_BOX_LOCATOR = By.id("passwd");
	private final By SUBMIT_BUTTON_LOCATOR = By.id("SubmitLogin");

	public AccountPage doLoginWith(String emailAddress, String password) {
		enterText(EMAIL_TEXT_BOX_LOCATOR, emailAddress);
		enterText(PSWD_TEXT_BOX_LOCATOR, password);
		clickOn(SUBMIT_BUTTON_LOCATOR);
		logger.info("Performing login action with email: " + emailAddress + " and password: " + password);
		AccountPage accountPage = new AccountPage(getDriver());
		return accountPage;
	}
}
