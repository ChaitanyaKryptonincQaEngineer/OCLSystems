package com.ocl.qa.testcases;

import java.awt.AWTException;
import java.awt.Robot;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class ServiceItemTest extends OCLBase {

	@BeforeMethod
	public void setUp() throws AWTException {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		servicesPage = dashboardPage.clickingServices();
		serviceItemPage = servicesPage.clickingOnServiceItemTab();
		robot = new Robot();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = false)
	public void verifyYouAreInsideServiceItemPage() {
		System.out.println("You are inside the Service Item page");
		String serviceItemPageTitle = serviceItemPage.userIsOnServiceItemPage();
		System.out.println("Service Item Page Title: " + serviceItemPageTitle);
		Assert.assertEquals(serviceItemPageTitle, "Service Item List", "Service Item page title does not match");
	}

	@Test(priority = 2, enabled = true)

	public void verifyuserCanAddNewServiceItem() {
		try {
			serviceItemPage.creatingaNewServiceItem();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test(priority = 3, enabled = false)
	public void verifyUserAbletoApplyActiveFilters() throws InterruptedException {
		System.out.println("Applying Active Filters");
		serviceItemPage.applyingFilters("Active");
	}

	@Test(priority = 4, enabled = false)
	public void verifyUserAbletoApplyInactiveFilters() throws InterruptedException {
		serviceItemPage.applyingFilters("Inactive");
	}

	@Test(priority = 5, enabled = false)
	public void verifyUserAbletoApplyAllFilters() throws InterruptedException {
		serviceItemPage.applyingFilters("All");
	}

	
	@AfterMethod(enabled = false)
	public void tearDown() {

		driver.quit();

		System.out.println("Driver closed successfully.");
	}
}
