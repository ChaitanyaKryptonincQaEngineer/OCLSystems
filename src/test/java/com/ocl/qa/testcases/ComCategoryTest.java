package com.ocl.qa.testcases;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class ComCategoryTest extends OCLBase {

	@BeforeMethod
	public void setUp() throws InterruptedException, AWTException {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		servicesPage = dashboardPage.clickingServices();
		comCategoryPage = servicesPage.clickingOnCommodityCategoryTab();
		

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = true)
	public void verifyCommodityCategoryLabelText() {
		String labelText = comCategoryPage.getCommodityCategoryLabelText();
		Assert.assertEquals(labelText, "Commodity Category List", "Commodity Category label text is matching");
	}

	@Test(priority = 2, enabled = true)
	public void verifyCreatingNewCommodityCategory() {
		comCategoryPage.creatingNewCommodityCategory();

	}

	@Test(priority = 3, enabled = true)
	public void verifyUserAbletoApplyActiveFilters() throws InterruptedException {
		System.out.println("Applying Active Filters");
		comCategoryPage.applyingFilters("Active");
	}

	@Test(priority = 4, enabled = true)
	public void verifyUserAbletoApplyInactiveFilters() throws InterruptedException {
		comCategoryPage.applyingFilters("Inactive");
	}

	@Test(priority = 5, enabled = true)
	public void verifyUserAbletoApplyAllFilters() throws InterruptedException {
		comCategoryPage.applyingFilters("All");
	}

	@AfterMethod(enabled = true)
	public void treeDown() {
		driver.quit();
	}

}
