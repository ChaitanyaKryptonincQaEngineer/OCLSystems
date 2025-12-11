package com.ocl.qa.testcases;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class ClientTest extends OCLBase {

	@BeforeMethod
	public void setUp() throws AWTException {
		driverIntialization();

		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		clientPage = dashboardPage.clickingClients();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // Wait for the page to load completely
	}

	@Test(priority = 1, enabled = false)
	public void verifyYouareinsideClientPage() {
		String str = clientPage.gettingClientLabelText();
		Assert.assertEquals(str, "Clients");
		System.out.println(str);
	}

	@Test(priority = 2, enabled = false)
	public void verifyuserAbletoAddNewclient() throws InterruptedException {
		String newClient = clientPage.creatingNewClient();
		System.out.println("New Client Created: " + newClient);

	}
	
	@Test(enabled = true, dependsOnMethods = {"verifyuserAbletoAddNewclient"})
	public void verifyUserAbleToVerifyClient() throws InterruptedException {
		clientPage.verifyingTheClient();
	}

	@Test(priority = 3, enabled = false)
	public void verifyUserAbletoApplyActiveFilters() throws InterruptedException {
		System.out.println("Applying Active Filters");
		clientPage.applyingFilters("Active");
	}

	@Test(priority = 4, enabled = false)
	public void verifyUserAbletoApplyInactiveFilters() throws InterruptedException {
		clientPage.applyingFilters("Inactive");
	}

	@Test(priority = 5, enabled = false)
	public void verifyUserAbletoApplyAllFilters() throws InterruptedException {
		clientPage.applyingFilters("All");
	}

	@AfterMethod(enabled = false)
	public void treeDown() {
		driver.quit();
	}

}
