package com.ocl.qa.testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class DashboardTest extends OCLBase {

	public DashboardTest() {

		super();
	}

	@BeforeMethod
	public void setUp() {

		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("password"));
		dashboardPage = loginPage.submittingLoginDetails();

	}

	@Test
	public void gettingDashboardText() {
		String str = dashboardPage.gettingDashboardText();
		System.out.println(str);
	}

	@AfterMethod
	public void treeDown() {
		driver.quit();
	}
}
