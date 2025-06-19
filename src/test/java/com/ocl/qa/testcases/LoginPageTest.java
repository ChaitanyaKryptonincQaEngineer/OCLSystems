package com.ocl.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class LoginPageTest extends OCLBase {

	public LoginPageTest() {

		super();
	}

	@BeforeMethod
	public void setUp() {
		driverIntialization();
		loginPage = new LoginPage();
	}

	@Test
	public void verifyLoginPageTitle() {

		String title = loginPage.loginPageTitle();
		Assert.assertEquals(title, "OCL - Your Gateway to Streamlined Operations and Smarter Decision-Making.");

	}

	@Test
	public void verifyUserabletoLoginSuccessfully() {
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
	}

	@AfterMethod
	public void treeDown() {

		driver.quit();
	}
}
