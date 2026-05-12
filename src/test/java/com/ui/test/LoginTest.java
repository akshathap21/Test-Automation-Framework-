package com.ui.test;

import com.contants.Browser;
import com.ui.pages.AccountPage;
import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;

public class LoginTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//WebDriver driver = new ChromeDriver(); //Loose Coupling
		
		HomePage homePage = new HomePage(Browser.CHROME, true);

		
		LoginPage loginPage = homePage.goToLoginPage();
		AccountPage accountPage = loginPage.doLoginWith("jopoyom149@pertok.com", "password");
		String userName = accountPage.getUserName();
		System.out.println(userName);
//		BrowserUtility  bU = new BrowserUtility(driver);
//		
//		bU.goToWebsite("https://automationpractice.techwithjatin.com/");
//		bU.maximizeWindow();
//		
//		By signInLocator = By.xpath("//a[contains(text(),'Sign in')]");
//		bU.clickOn(signInLocator);
//		
//		By emailTextBoxLocator = By.id("email");
//		bU.enterText(emailTextBoxLocator, "akshatha@gmail.com");
//		
//		By passwordTextBoxLocator = By.id("passwd");
//		bU.enterText(passwordTextBoxLocator, "password");
//		
//		By submitButtonLocator = By.id("SubmitLogin");
//		bU.clickOn(submitButtonLocator);
		
	}

}
