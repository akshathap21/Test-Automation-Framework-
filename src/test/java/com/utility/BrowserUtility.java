package com.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.contants.Browser;

public abstract class BrowserUtility {


//		private WebDriver driver; 
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();

	public WebDriver getDriver() {
//			return driver;
		return driver.get();
		}

		public void setDriver(WebDriver driver) {
//			this.driver = driver;
			this.driver.set(driver);
		}

	public BrowserUtility(WebDriver driver) {
		super();
		// TODO Auto-generated constructor stub
//		this.driver = driver;
		this.driver.set(driver);
	}
	
	
	
	
	public BrowserUtility(Browser browser, boolean isHeadless) {
		if(browser== Browser.CHROME) {
			if(isHeadless) {
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--headless=old");
				options.addArguments("--window-size=1920,1080");
				driver.set(new ChromeDriver(options));
			}else {
			driver.set(new ChromeDriver());
			}
		}
		else {
			System.err.println("Invalid broswser name, please select chrome");
		}
	}
	
//	public BrowserUtility(Browser browser) {
//		if(browser == Browser.CHROME) {
//			driver = new ChromeDriver();
//			
//		}
//		else {
//			System.err.println("Invalid broswser name, please select chrome");
//		}
//	}
	
	public String takeScreenShot(String filePath) {
		// code to take screenshot
		TakesScreenshot screenshot= (TakesScreenshot) driver.get(); 
		File screenshotData = screenshot.getScreenshotAs(OutputType.FILE);
		Date date = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		String timeStamp = dateFormat.format(date);
		String path = System.getProperty("user.dir")+"//screenshots//"+filePath + "."+timeStamp+".png";
		File screenshotDataFile = new File (path);
		try {
			FileUtils.copyFile(screenshotData, screenshotDataFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return path;
	}
	
	public void goToWebsite(String url) {
//		driver.get(url);
		driver.get().get(url);
	}
	
	public void maximizeWindow() {
//		driver.manage().window().maximize();
		driver.get().manage().window().maximize();
	}
	
	public void clickOn(By locator) {
		
//		WebElement element = driver.findElement(locator);
		WebElement element = driver.get().findElement(locator);
		element.click();
	}
	
	public void enterText(By locator, String text) {
//		WebElement element = driver.findElement(locator);
		WebElement element = driver.get().findElement(locator);
		element.sendKeys(text);
	}
	
	public String getVisibleText(By locator) {
//		WebElement element = driver.findElement(locator);
		WebElement element = driver.get().findElement(locator);
		return element.getText();
	}
	
	

}
