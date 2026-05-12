package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.contants.Browser;
import com.contants.Env;
import com.utility.BrowserUtility;
import com.utility.JSONUtility;
import com.utility.PropertiesUtil;

public final class HomePage extends BrowserUtility {
	
	private static final By SIGN_IN_LOCATOR = By.xpath("//a[contains(text(),\"Sign in\")]");
	
	
	public HomePage(Browser browserName, boolean isHeadless) {
		super(browserName, isHeadless);
//		goToWebsite(PropertiesUtil.readProperty(Env.QA,"URL"));
		goToWebsite(JSONUtility.readJSON().getUrl());
		maximizeWindow();
	}

	
	public HomePage(WebDriver driver) {
		super(driver);
		goToWebsite(JSONUtility.readJSON().getUrl());
		maximizeWindow();
	}


	public LoginPage goToLoginPage() {
		clickOn(SIGN_IN_LOCATOR);
		
		LoginPage loginPage = new LoginPage(getDriver());
		return loginPage;
	}
	public void quit() {
		getDriver().quit();
	}

}
