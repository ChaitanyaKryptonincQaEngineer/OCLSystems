package com.ocl.qa.testcases;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;
import com.ocl.qa.pages.TaxSetupPage;

public class TaxsetupTest extends OCLBase {


	@BeforeMethod
	public void setUp() {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		settingsPage = dashboardPage.clickingOnSettings();
		taxSetupPage = settingsPage.clickingOnTaxSetup();
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = true)
	public void verifyYouareinsideTaxSetupPage() {
		System.out.println("You are inside the Tax setup page");
		String taxSetupPageTitle = taxSetupPage.getTaxSetupPageTitle();
		System.out.println("Tax Setup Page Title: " + taxSetupPageTitle);
		Assert.assertEquals(taxSetupPageTitle, "Tax Setup", "Tax Setup page title does not match");
	}

	@Test(priority = 2, enabled = true, groups = { "Regression" })
	public void verifyuserabletoAddNewTax() {
		taxSetupPage.creatingNewTax();
	}

	@Test(priority = 3, enabled = true, dependsOnMethods = { "verifyuserabletoAddNewTax" }, groups = { "Regression" })

	public void verifyuserabletoAddNewTaxRate() throws InterruptedException, AWTException {
		TaxSetupPage.managingTax();

	}

	@Test(priority = 4, enabled = true, groups = { "Regression" })
	public void verifyuserabletoEditTaxname() throws InterruptedException, AWTException {
		TaxSetupPage.editingTaxname();
	}

	@Test(priority = 5, enabled = true, dependsOnMethods = { "verifyuserabletoAddNewTaxRate" }, groups = {
			"Regression" })
	public void verifyuserabletoEditTaxRate() throws InterruptedException, AWTException {
		TaxSetupPage.editingTaxRate();

	}

	@AfterMethod(enabled = true)
	public void tearDown() {
		driver.quit();
	}

}
