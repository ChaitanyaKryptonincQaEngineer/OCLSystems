package com.ocl.qa.base;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class OCLExtentReports {

	static ExtentReports extent;
	static ExtentSparkReporter report;

	public static ExtentReports reportGenerator() {

		File file = new File(System.getProperty("user.dir") + "/test-output/Results");
		report = new ExtentSparkReporter(file);
		report.config().setReportName("OCL Automation Test Results");
		report.config().setDocumentTitle("OCL Automation Test Report");

		extent = new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("OS", "Windows");

		return extent;
	}
}
