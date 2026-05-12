package com.ui.listeners;

import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.utility.LoggerUtility;

public class TestListener2 implements ITestListener {
	Logger logger = LoggerUtility.getLogger(this.getClass());
	
	ExtentSparkReporter sparkReporter;
	ExtentReports extentReports;
	ExtentTest extentTest;
	
	public void onTestStart(ITestResult result) {
		logger.info("Starting test case: " + result.getMethod().getMethodName());
		logger.info("Test case description: " + result.getMethod().getDescription());
		logger.info("Test case groups: " + String.join(", ", result.getMethod().getGroups()));
		
		extentTest = extentReports.createTest("Starting test case: " ,result.getMethod().getMethodName());
	  }
	
	 public void onTestSuccess(ITestResult result) {
		    logger.info("Test case passed: " + result.getMethod().getMethodName());
		    extentTest.log(Status.PASS ,result.getMethod().getMethodName());
		  }
	 
	 public void onTestFailure(ITestResult result) {
		    logger.error("Test case failed: " + result.getMethod().getMethodName());
		    logger.error("Reason for failure: " + result.getThrowable().getMessage());
		    extentTest.log(Status.FAIL ,result.getMethod().getMethodName());
			  }
	 
	 public void onTestSkipped(ITestResult result) {
		   logger.warn("Test case skipped: " + result.getMethod().getMethodName());
		    if(result.getThrowable() != null) {
		    	logger.warn("Reason for skipping: " + result.getThrowable().getMessage());
		    }
		    extentTest.log(Status.SKIP,result.getMethod().getMethodName());
			 }
	 
	 public void onStart(ITestContext context) {
		   logger.info("Starting test suite: " + context.getName());
		   sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/test-output/ExtentReport.html");
		   extentReports = new ExtentReports();
		   extentReports.attachReporter(sparkReporter);
		  }
	 
	 public void onFinish(ITestContext context) {
		   logger.info("Finished test suite: " + context.getName());
		   extentReports.flush();
		  }

}
