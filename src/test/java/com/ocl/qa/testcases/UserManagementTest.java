package com.ocl.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class UserManagementTest extends OCLBase {

	@BeforeMethod
	public void setUp() {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		settingsPage = dashboardPage.clickingOnSettings();
		userManagementPage = settingsPage.clickingOnUserManagement();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = true)
	public void verifyYouAreInsideUserManagementPage() {
		System.out.println("You are inside the User Management page");
		String userManagementPageTitle = userManagementPage.getUserManagementPageTitle();
		System.out.println("User Management Page Title: " + userManagementPageTitle);
		Assert.assertEquals(userManagementPageTitle, "User List", "User Management page title does not match");
	}

	@Test(priority = 2, enabled = true, groups = { "Regression" })
	public void verifyUserableToCreateNewRole() {

		userManagementPage.creatingNewRole();
	}

	@AfterMethod(enabled = true)
	public void tearDown() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.quit();
	}
}
