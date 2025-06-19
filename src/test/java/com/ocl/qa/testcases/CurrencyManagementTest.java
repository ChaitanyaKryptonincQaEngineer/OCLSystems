package com.ocl.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class CurrencyManagementTest extends OCLBase {

	@BeforeMethod
	public void setUp() {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		settingsPage = dashboardPage.clickingOnSettings();
		currencyManagementPage = settingsPage.clickCurrencyManagement();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = true)
	public void verifyYouAreInsideCurrencyManagementPage() {
		String str = currencyManagementPage.userInsideCurrencyManagementPage();
		Assert.assertEquals(str, "Currency List");
		System.out.println(str);
	}

	@Test(priority = 2, enabled = true)
	public void verifyUserCanAddNewCurrency() {
		try {
			currencyManagementPage.addingNewCurrency();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Test(priority = 3, enabled = true)
	public void verifyuserabletoapplyactiveFilters() throws InterruptedException {
		currencyManagementPage.applyingFilters("Active");
	}

	@Test(priority = 4, enabled = true)
	public void verifyuserabletoapplyinactiveFilters() throws InterruptedException {
		currencyManagementPage.applyingFilters("Inactive");
	}

	@Test(priority = 5, enabled = true)
	public void verifyuserabletoapplyallFilters() throws InterruptedException {
		currencyManagementPage.applyingFilters("All");
	}

	@AfterMethod(enabled = true)
	public void treeDown() {
		driver.quit();
	}
}
