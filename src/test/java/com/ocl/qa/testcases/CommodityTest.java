package com.ocl.qa.testcases;

import java.awt.AWTException;
import java.awt.Robot;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class CommodityTest extends OCLBase {

	@BeforeMethod
	public void setUp() throws AWTException {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		servicesPage = dashboardPage.clickingServices();
		commodityPage = servicesPage.clickingOnCommodityTab();
		robot = new Robot();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = false)
	public void verifyYouAreInsideCommodityPage() {
		System.out.println("You are inside the Commodity page");
		String commodityPageTitle = commodityPage.getCommodityLabelText();
		System.out.println("Commodity Page Title: " + commodityPageTitle);
		Assert.assertEquals(commodityPageTitle, "Commodity List", "Commodity page title does not match");
	}

	@Test(priority = 2, enabled = true)
	public void verifyUserCanAddNewCommodity() {
		try {
			commodityPage.creatingNewCommodity();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 3, enabled = false)
	public void verifyUserAbletoApplyActiveFilters() throws InterruptedException {
		System.out.println("Applying Active Filters");
		commodityPage.applyingFilters("Active");
	}

	@Test(priority = 4, enabled = false)
	public void verifyUserAbletoApplyInactiveFilters() throws InterruptedException {
		commodityPage.applyingFilters("Inactive");
	}

	@Test(priority = 5, enabled = false)
	public void verifyUserAbletoApplyAllFilters() throws InterruptedException {
		commodityPage.applyingFilters("All");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
		System.out.println("Driver is closed");
	}
}
