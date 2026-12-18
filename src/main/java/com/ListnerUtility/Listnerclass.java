package com.ListnerUtility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.ParabankgenericUtility.BaseClass;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listnerclass implements ITestListener,ISuiteListener{
	public static ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		ExtentSparkReporter spark=new ExtentSparkReporter ("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suite Result");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
	}
	
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		String testName= result.getMethod().getMethodName();
		ITestListener.super.onTestFailure(result);
		
		TakesScreenshot eDriver=(TakesScreenshot) BaseClass.sdriver;
	    String filePath=eDriver.getScreenshotAs(OutputType.BASE64);
	    
	    String time=new Date().toString().replace(" ","_").replace(":","_");
	    
		test.addScreenCaptureFromBase64String(filePath, testName+"_"+time);
		test.log(Status.FAIL, result.getMethod().getMethodName()+"==> FAILED<====");
	}
}