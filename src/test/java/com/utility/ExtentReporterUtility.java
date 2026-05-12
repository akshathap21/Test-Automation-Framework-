package com.utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterUtility {
	private static ExtentReports extentReports ;
	private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	public static void setUpSparkReprorter(String reportName) {
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/test-output/"+reportName+".html");
		 extentReports = new ExtentReports();
		extentReports.attachReporter(sparkReporter);
		}	
	
	public static void createTest(String testName) {
		extentTest.set(extentReports.createTest(testName));
	}
	
	public static ExtentTest getTest() {
		return extentTest.get();
	}
	
	public static void flushReport() {
		extentReports.flush();
	}
	
	
}
