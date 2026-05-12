package com.ui.listeners;

import org.testng.ITestResult;

import com.contants.Env;
import com.utility.JSONUtility;
import com.utility.PropertiesUtil;

public class MyRetryAnalyzer implements org.testng.IRetryAnalyzer {

//	private static final int MAX_RETRY_COUNT = PropertiesUtil.readProperty(Env.QA, "MAX_NO_OF_ATTEMPTS") != null ? Integer.parseInt(PropertiesUtil.readProperty(Env.QA, "MAX_NO_OF_ATTEMPTS")) : 0;
private	static final int MAX_RETRY_COUNT = JSONUtility.readJSON().getMAX_NO_OF_ATTEMPTS();
	private int currentCount = 0;

	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(currentCount < MAX_RETRY_COUNT) {
			currentCount++;
			return true;
		}
		return false;
	}

}
