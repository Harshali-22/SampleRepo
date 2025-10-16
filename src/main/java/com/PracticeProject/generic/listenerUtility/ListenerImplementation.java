package com.PracticeProject.generic.listenerUtility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.PracticeProject.generic.webDriverUtility.UtilityClassObject;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImplementation implements ISuiteListener,ITestListener {

	ExtentReports report;
	ExtentTest test;
	String testName;
	@Override
	public void onStart(ISuite suite) {
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/Report.html");
		spark.config().setDocumentTitle("Suite Report");
		spark.config().setReportName("Report");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("Browser", "Chrome");
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		testName=result.getMethod().getMethodName();
		test=report.createTest(testName);
		UtilityClassObject.setTest(test);
		test.log(Status.INFO, testName+" ===>Execution started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, testName+" ===>Execution Completed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.log(Status.FAIL, testName+" ===>Execution Failed");
		TakesScreenshot ts=(TakesScreenshot)UtilityClassObject.getDriver();
		String filepath=ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filepath, testName);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, testName+" ===>Execution Skipped");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

	
}
