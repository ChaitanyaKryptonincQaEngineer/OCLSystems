package com.ocl.qa.testcases;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class ServicesTest extends OCLBase {

	@BeforeMethod
	public void setUp() throws AWTException {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("username"), prop.getProperty("password"));
		dashboardPage = loginPage.submittingLoginDetails();
		servicesPage = dashboardPage.clickingServices();
	}

	@Test(priority = 1, enabled = true)
	public void verifyYouareinsideServicesPage() {
		String str = servicesPage.checkingyouareinsideServicesPage();
		Assert.assertEquals(str, "Services List");
		System.out.println(str);
	}

	@Test(priority = 2, enabled = true)
	public void verifyUserabletoSelectBusinessSegment() {
		servicesPage.clickingOnBusinessSegmentDropdown();
	}

	@Test(priority = 3, enabled = true)
	public void verifyuserabletoaddnewService() {
		try {
			servicesPage.creatingNewService();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test(priority = 4, enabled = true, dependsOnMethods = "verifyuserabletoaddnewService")
	public void verifyUserabletoMapserviceItem() {

		servicesPage.clickingOnServiceManagementTab();
	}

	@Test(priority = 5, enabled = true)
	public void verifyUserabletoCreateGroup() throws InterruptedException {

		servicesPage.creatingNewGroup();
	}

	@AfterMethod(enabled = true)
	public void treeDown() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.quit();
	}

}
