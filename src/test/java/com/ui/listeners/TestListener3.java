package com.ui.listeners;

import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.ui.test.TestBase;
import com.utility.BrowserUtility;
import com.utility.ExtentReporterUtility;
import com.utility.LoggerUtility;

public class TestListener3 implements ITestListener {
	Logger logger = LoggerUtility.getLogger(this.getClass());
	
	public void onTestStart(ITestResult result) {
		logger.info("Starting test case: " + result.getMethod().getMethodName());
		logger.info("Test case description: " + result.getMethod().getDescription());
		logger.info("Test case groups: " + String.join(", ", result.getMethod().getGroups()));
		
		ExtentReporterUtility.createTest( result.getMethod().getMethodName());
	  }
	
	 public void onTestSuccess(ITestResult result) {
		    logger.info("Test case passed: " + result.getMethod().getMethodName());
		    ExtentReporterUtility.createTest(Status.PASS + " : " + result.getMethod().getMethodName());
		  }
	 
	 public void onTestFailure(ITestResult result) {
		    logger.error("Test case failed: " + result.getMethod().getMethodName());
		    logger.error("Reason for failure: " + result.getThrowable().getMessage());
		    ExtentReporterUtility.getTest().log(Status.FAIL ,result.getMethod().getMethodName());
//		    extentTest.log(Status.FAIL ,result.getMethod().getMethodName());
		    
		  Object testclass=   result.getInstance();
		  BrowserUtility browserUtility= ((TestBase)testclass).getInstance();
		  logger.info("Capturing screenshot for failed test case: " + result.getMethod().getMethodName());
		  String screenshotPath = browserUtility.takeScreenShot(result.getMethod().getMethodName());
		  
		  ExtentReporterUtility.getTest().addScreenCaptureFromPath(screenshotPath);
		  logger.info("Screenshot captured and added to the report for test case: " + result.getMethod().getMethodName());
			  }
	 
	 public void onTestSkipped(ITestResult result) {
		   logger.warn("Test case skipped: " + result.getMethod().getMethodName());
		    if(result.getThrowable() != null) {
		    	logger.warn("Reason for skipping: " + result.getThrowable().getMessage());
		    }
		    ExtentReporterUtility.getTest().log(Status.SKIP,result.getMethod().getMethodName());
		    
//		    extentTest.log(Status.SKIP,result.getMethod().getMethodName());
			 }
	 
	 public void onStart(ITestContext context) {
		   logger.info("Starting test suite: " + context.getName());
		   ExtentReporterUtility.setUpSparkReprorter("Extent-Report");// creating the report with the name "Extent-Report.html" in the test-output folder
		
		 }
	 
	 public void onFinish(ITestContext context) {
		   logger.info("Finished test suite: " + context.getName());
		  ExtentReporterUtility.flushReport();
//		   extentReports.flush();
		  }

}
