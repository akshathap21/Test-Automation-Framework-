package com.ui.test;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.contants.Browser;
import com.ui.pages.HomePage;
import com.utility.BrowserUtility;
import com.utility.LambdaTestUtility;
import com.utility.LoggerUtility;

public class TestBase {
	protected HomePage homePage;
	Logger logger = LoggerUtility.getLogger(this.getClass());
	
	//the headless variable is not used anymore after parameterization because the value will be passed from the testng.xml file.
//	private boolean isHeadless = false; // Set this to true if you want to run tests in headless mode
	private boolean isRemote; // Set this to true if you want to run tests on LambdaTest
	
	@Parameters({"browser","isHeadless", "isRemote"}) // this is a testng annotation
	
	
	@BeforeMethod(description = " Load the homepage of the website")
	public void setUp(ITestResult result , 
		@Optional("chrome")	String browser, @Optional("true") boolean isHeadless, @Optional("false") boolean isRemote) {
	
		this.isRemote = isRemote;
		
		WebDriver remoteDriver;
		if(isRemote) {
			
		remoteDriver= 	LambdaTestUtility.initializeLambdaTestSession(browser, result.getMethod().getMethodName());
		 homePage = new HomePage(remoteDriver);
		}
		else {
			logger.info("Setting up the test environment and loading the homepage");
		homePage = new HomePage(Browser.valueOf(browser.toUpperCase()),  isHeadless);
		}
		
	}
	
	public BrowserUtility getInstance() { // here the return type is BrowserUtility which is the parent class of HomePage, 
		//so we can return the object of HomePage as it is a child class of BrowserUtility.
		return homePage;
	}
	
	@AfterMethod(description = " Quit the browser after each test method")
	public void tearDown(ITestResult result) {
		logger.info("Tearing down the test environment and quitting the browser");
		if(isRemote) {
			LambdaTestUtility.quitSession();
		}
		else {
			homePage.quit();
		}
		
	}
	
}
