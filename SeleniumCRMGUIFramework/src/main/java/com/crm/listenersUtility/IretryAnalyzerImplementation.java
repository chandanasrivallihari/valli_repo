package com.crm.listenersUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class IretryAnalyzerImplementation implements IRetryAnalyzer {

	int count = 0 ;
	int fCount = 3;
	
	@Override
	public boolean retry(ITestResult result) {
		
		if(count<fCount) {
			count++;
			return true;
		}
		return false;
	}
}
