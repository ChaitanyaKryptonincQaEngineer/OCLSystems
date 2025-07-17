package com.ocl.qa.testcases;

import java.awt.AWTException;
import java.awt.Robot;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class PackagingTest extends OCLBase {

	@BeforeMethod
	public void setUp() throws AWTException {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		servicesPage = dashboardPage.clickingServices();
		packagingPage = servicesPage.clickingOnPackagingTab();
		robot = new Robot();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = true)
	public void verifyUserisInsidePackagingPage() {
		String packagingLabel = packagingPage.getPackagingLabelText();
		Assert.assertEquals(packagingLabel, "Packaging List", "User is not inside Packaging Page");
	}

	@Test(priority = 2, enabled = true)
	public void verifyUserCanCreateNewPackaging() {

		packagingPage.creatingNewPackaging();

	}

	@Test(priority = 3, enabled = true)
	public void verifyUserAbletoApplyActiveFilters() throws InterruptedException {
		System.out.println("Applying Active Filters");
		packagingPage.applyingFilters("Active");
	}

	@Test(priority = 4, enabled = true)
	public void verifyUserAbletoApplyInactiveFilters() throws InterruptedException {
		packagingPage.applyingFilters("Inactive");
	}

	@Test(priority = 5, enabled = true)
	public void verifyUserAbletoApplyAllFilters() throws InterruptedException {
		packagingPage.applyingFilters("All");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
		System.out.println("Driver closed successfully.");
	}
	
}
