package com.ui.listeners;

import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.utility.LoggerUtility;

public class TestListener implements ITestListener {
	Logger logger = LoggerUtility.getLogger(this.getClass());
	public void onTestStart(ITestResult result) {
		logger.info("Starting test case: " + result.getMethod().getMethodName());
		logger.info("Test case description: " + result.getMethod().getDescription());
		logger.info("Test case groups: " + String.join(", ", result.getMethod().getGroups()));
	  }
	
	 public void onTestSuccess(ITestResult result) {
		    logger.info("Test case passed: " + result.getMethod().getMethodName());
		  }
	 
	 public void onTestFailure(ITestResult result) {
		    logger.error("Test case failed: " + result.getMethod().getMethodName());
		    logger.error("Reason for failure: " + result.getThrowable().getMessage());
		  }
	 
	 public void onTestSkipped(ITestResult result) {
		   logger.warn("Test case skipped: " + result.getMethod().getMethodName());
		    if(result.getThrowable() != null) {
		    	logger.warn("Reason for skipping: " + result.getThrowable().getMessage());
		    }
		  }
	 
	 public void onStart(ITestContext context) {
		   logger.info("Starting test suite: " + context.getName());
		  }
	 
	 public void onFinish(ITestContext context) {
		   logger.info("Finished test suite: " + context.getName());
		  }

}
