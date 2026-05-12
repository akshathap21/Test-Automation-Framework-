package com.utility;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LambdaTestUtility {
	  public static final String HUB_URL = "https://hub.lambdatest.com/wd/hub";
	    private static ThreadLocal<WebDriver> driverLocal = new ThreadLocal<WebDriver>();
	    private static ThreadLocal<DesiredCapabilities>  capabilitiesLocal = new ThreadLocal<DesiredCapabilities>();
	 
	    
	    public static WebDriver initializeLambdaTestSession(String browserName , String testName)
	    {
	    	 DesiredCapabilities capabilities = new DesiredCapabilities();
	         capabilities.setCapability("browserName", browserName);
	         capabilities.setCapability("browserVersion", "latest");
	         Map<String, Object> ltOptions = new HashMap<>();
	         ltOptions.put("user", "akshathap21");
	         ltOptions.put("accessKey","LT_dRhcvYwRkCfeHpalfLXgnb8cQhzqUb13WB0I2pFyv03f4zg");
	         ltOptions.put("build", "Selenium 4");
	         ltOptions.put("name", testName);
	         ltOptions.put("platformName", "Windows 10");
	         ltOptions.put("seCdp", true);
	         ltOptions.put("selenium_version", "latest");
	         capabilities.setCapability("LT:Options", ltOptions);
	         capabilitiesLocal.set(capabilities); // Store capabilities in ThreadLocal
	         WebDriver driver = null;
			try {
				driver = new RemoteWebDriver(new URL(HUB_URL), capabilitiesLocal.get());
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			;
	         driverLocal.set(driver); // Store WebDriver instance in ThreadLocal
	         System.out.println(driverLocal);
	         
	         return driverLocal.get();
	    }
	    
	    public static void quitSession() {
	        if (driverLocal.get() != null) {
	            driverLocal.get().quit();  // for ending the session
	            driverLocal.remove(); // Remove the WebDriver instance from ThreadLocal, remove method is for removing the value from the 
	            //ThreadLocal variable for the current thread, ensuring that it doesn't hold onto any references that could lead to memory leaks.
	        }
	        if (capabilitiesLocal.get() != null) {
	            capabilitiesLocal.remove(); // Remove the DesiredCapabilities instance from ThreadLocal
	        }
	    }
	    
}
