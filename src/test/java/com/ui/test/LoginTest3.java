package com.ui.test;

import static org.testng.Assert.assertEquals;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.contants.Browser;
import com.ui.pages.HomePage;
import com.ui.pojo.User;
import com.utility.LoggerUtility;

//@Listeners(com.ui.listeners.TestListener.class)
//@Listeners(com.ui.listeners.TestListener2.class)
@Listeners(com.ui.listeners.TestListener3.class)
public class LoginTest3 extends TestBase{
//	HomePage homePage; // this is moved to TestBase class as it is common for all the test classess, 
//there it is made protected so that it can be accessed by the child classess. 
//hence the object creation is not required here.
	Logger logger = LoggerUtility.getLogger(this.getClass());

// the below is used when loginTest3 doesnt extends TestBase 
//	@BeforeMethod(description = " Load the homepage of the website")
//	public void setUp() {
//		logger.info("Setting up the test environment and loading the homepage");
//		homePage = new HomePage(Browser.CHROME, true);
//	}

	@Test(description = "Verify with valid user is able to login to the application", groups = { "sanity", "e2e" }	,
			dataProviderClass = com.ui.dataprovider.LoginDataProvider.class , dataProvider = "LoginDataprovider" , 	
			retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
	public void loginTest(User user) throws InterruptedException {
		// TODO Auto-generated method stub
		// WebDriver driver = new ChromeDriver(); //Loose Coupling

		// this line doesnt belong to the test, so lets remove it====> HomePage homePage = new HomePage(Browser.CHROME);
		//the above is moved to @BeforeMethod which will be executed before test.
		
//		assertEquals(homePage.goToLoginPage().doLoginWith("jopoyom149@pertok.com", "password").getUserName(), "Akshatha P");
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmail(), user.getPassword()).getUserName(), "Akshatha P");

	}
	
	@Test(description = "Verify with valid user is able to login to the application using CSV Data", groups = { "sanity", "e2e" }	,
			dataProviderClass = com.ui.dataprovider.LoginDataProvider.class , dataProvider = "loginCSVDataProvider" )
	public void loginCSVTest(User user) throws InterruptedException {
//		Logger logger = LoggerUtility.getLogger(this.getClass());
//		logger.info("Starting login csv test case");
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmail(), user.getPassword()).getUserName(), "Akshatha P");
//		logger.info("Completed login csv test case");
	}

	@Test(description = "Verify with valid user is able to login to the application using Excel Data", groups = { "sanity", "e2e" }	,
			dataProviderClass = com.ui.dataprovider.LoginDataProvider.class , dataProvider = "loginExcelDataProvider" )
	public void loginExcelTest(User user) throws InterruptedException {
		
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmail(), user.getPassword()).getUserName(), "Akshatha P");
		

	}
}
