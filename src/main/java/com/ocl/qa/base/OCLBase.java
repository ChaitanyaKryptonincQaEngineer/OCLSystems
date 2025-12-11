package com.ocl.qa.base;

import java.awt.Robot;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.asserts.SoftAssert;

import com.ocl.qa.pages.ClientTypePage;
import com.ocl.qa.pages.ClientWorkFlowTypePage;
import com.ocl.qa.pages.ClientsPage;
import com.ocl.qa.pages.ComCategoryPage;
import com.ocl.qa.pages.CommodityPage;
import com.ocl.qa.pages.CurrencyManagementPage;
import com.ocl.qa.pages.DashboardPage;
import com.ocl.qa.pages.LoginPage;
import com.ocl.qa.pages.PackagingPage;
import com.ocl.qa.pages.RatecardPage;
import com.ocl.qa.pages.ServiceItemPage;
import com.ocl.qa.pages.ServicesPage;
import com.ocl.qa.pages.SettingsPage;
import com.ocl.qa.pages.SuppliersPage;
import com.ocl.qa.pages.TaxSetupPage;
import com.ocl.qa.pages.UserManagementPage;
import com.ocl.qa.pages.WorkflowManagementPage;
import com.ocl.qa.utils.ExcelUtil;
import com.ocl.qa.utils.OCLUtil;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OCLBase {

	public static WebDriver driver;

	public static ExcelUtil excelUtil;
	public static Properties prop;
	public LoginPage loginPage;
	public DashboardPage dashboardPage;
	public ClientsPage clientPage;
	public OCLUtil oclUtil;
	public SuppliersPage suppliersPage;
	public ServicesPage servicesPage;
//	public MethodUtil methodUtil;
	public SettingsPage settingsPage;
	public TaxSetupPage taxSetupPage;
	public UserManagementPage userManagementPage;
	public ServiceItemPage serviceItemPage;
	public ComCategoryPage comCategoryPage;
	public CommodityPage commodityPage;
	public PackagingPage packagingPage;
	public RatecardPage rateCardPage;
	public CurrencyManagementPage currencyManagementPage;
	public WorkflowManagementPage workflowManagementPage;
	public ClientTypePage clientTypePage;
	public ClientWorkFlowTypePage clientWorkFlowTypePage;
	public SoftAssert softAssert;
	public Actions actions;
	public static Robot robot;

	public OCLBase() {
		try {
			prop = new Properties();
			FileInputStream fileIn = new FileInputStream(
					System.getProperty("user.dir") + "\\src\\main\\java\\com\\ocl\\qa\\config\\OCLConfig.properties");
			prop.load(fileIn);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	@SuppressWarnings("deprecation")
	public WebDriver driverIntialization() {

		String browserName = prop.getProperty("browser");
		System.out.println("browser " + browserName);

		switch (browserName.toLowerCase()) {
		case "chrome": {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;
		}
		case "edge": {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
		}
		case "firefox": {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + browserName.toLowerCase());
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(OCLUtil.IMPLICIT_UNIT_VALUE, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(OCLUtil.PAGE_UNIT_VALUE, TimeUnit.SECONDS);

		driver.get(prop.getProperty("devUrl"));

		return driver;
	}

	public String takingPageScreenShot(String methodName, WebDriver driver) {
		// Null check for driver
		if (driver == null) {
			System.err.println("Error: WebDriver is null. Screenshot cannot be captured.");
			return null;
		}

		String fileName = methodName + ".png";
		String screenshotDir = System.getProperty("user.dir") + "/screenshots/";

		// Create the directory if it doesn't exist
		File dir = new File(screenshotDir);
		if (!dir.exists()) {
			dir.mkdir(); // Create directory if it doesn't exist
		}

		String filePath = screenshotDir + fileName;
		try {
			// Take screenshot and store it in the specified file
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshot, new File(filePath));
			System.out.println("Screenshot saved to: " + filePath);
			return filePath; // Return the path to the screenshot
		} catch (IOException e) {
			System.err.println("Failed to capture screenshot: " + e.getMessage());
			e.printStackTrace();
			return null;
		}
	}

	public void deletePreviousFailureScreenshots(String currentTestName) {
		String reportsFolderPath = System.getProperty("user.dir") + "//screenshots//";
		File reportsFolder = new File(reportsFolderPath);

		if (reportsFolder.exists() && reportsFolder.isDirectory()) {
			File[] files = reportsFolder.listFiles();

			// Delete previous failure screenshots for the current test
			for (File file : files) {
				if (file.getName().startsWith(currentTestName) && file.getName().endsWith(".png")) {
					if (!file.delete()) {
						System.out.println("Failed to delete file: " + file.getName());
					}
				}
			}
		} else {
			System.out.println("Reports folder not found: " + reportsFolderPath);
		}
	}
}
