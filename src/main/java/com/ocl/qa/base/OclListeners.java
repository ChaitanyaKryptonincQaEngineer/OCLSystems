package com.ocl.qa.base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class OclListeners extends OCLBase implements ITestListener {

	ExtentTest test;
	private ExtentReports extent = OCLExtentReports.reportGenerator();
	private ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		deletePreviousFailureScreenshots(result.getMethod().getMethodName());
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		logTestResult(result, Status.PASS, "Test Passed");

		String filePath = captureScreenshot(result);
		if (filePath != null && !filePath.isEmpty()) {
			try {
				test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
			} catch (Exception e) {
				System.err.println("Failed to attach screenshot to report.");
				e.printStackTrace();
			}
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test failed: " + result.getName());
		test.fail(result.getThrowable());

		String filePath = captureScreenshot(result);
		if (filePath != null && !filePath.isEmpty()) {
			try {
				test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
			} catch (Exception e) {
				System.err.println("Failed to attach screenshot to report.");
				e.printStackTrace();
			}
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test skipped: " + result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test suite started: " + context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test suite finished: " + context.getName());
		extent.flush();
	}

	private void logTestResult(ITestResult result, Status status, String message) {
		System.out.println(message + ": " + result.getName());
		ExtentTest test = extentTest.get();
		if (test != null) {
			test.log(status, message);
		}
	}

	private String captureScreenshot(ITestResult result) {
		WebDriver driver = getDriverFromResult(result);
		if (driver == null) {
			System.err.println("Error: WebDriver is null. Screenshot cannot be captured.");
			return null;
		}
		return takingPageScreenShot(result.getMethod().getMethodName(), driver);
	}

	private WebDriver getDriverFromResult(ITestResult result) {
		try {
			Object testInstance = result.getInstance();
			Class<?> testClass = result.getTestClass().getRealClass();
			return (WebDriver) testClass.getDeclaredField("driver").get(testInstance);
		} catch (Exception e) {
			System.err.println("Unable to retrieve WebDriver from test class: " + result.getName());
			return null;
		}
	}
}
