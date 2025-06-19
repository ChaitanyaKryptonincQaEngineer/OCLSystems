package com.ocl.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class SuppliersTest extends OCLBase {

	@BeforeMethod
	public void setUp() {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		suppliersPage = dashboardPage.clickingSuppliers();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test(priority = 1, enabled = false)
	public void verifyYouareinsideSuppliersPage() {
		String str = suppliersPage.gettingSupplierLabelText();
		Assert.assertEquals(str, "Suppliers");
		System.out.println(str);
	}

	@Test(priority = 2, enabled = false)
	public void verifyuserAbletoAddNewSupplier() {
		suppliersPage.creatingNewSupplier();
	}

	@Test(priority = 3, enabled = true)
	public void verifyuserabletoapplyactiveFilters() throws InterruptedException {
		suppliersPage.applyingFilters("Active");
	}

	@Test(priority = 4, enabled = true)
	public void verifyuserabletoapplyinactiveFilters() throws InterruptedException {
		suppliersPage.applyingFilters("Inactive");
	}

	@Test(priority = 5, enabled = true)
	public void verifyuserabletoapplyallFilters() throws InterruptedException {
		suppliersPage.applyingFilters("All");
	}

	@AfterMethod(enabled = true)
	public void treeDown() {
		driver.quit();
	}
}
