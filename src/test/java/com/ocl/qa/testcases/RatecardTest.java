package com.ocl.qa.testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class RatecardTest extends OCLBase {

	@BeforeMethod
	public void setUp() {
		driverIntialization();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		rateCardPage = dashboardPage.clickingOnRateCards();
		System.out.println("You clicked on Rate Card tab");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // Wait for the page to load completely
	}

	@Test
	public void verifyUserAblleToSelectBusinessSegment() {
		System.out.println("You are inside the Rate card page");
		rateCardPage.selectingBusinessSegment();
	}

	@Test
	public void verifyUserAbleToSelectService() {
		
		System.out.println("You are selecting the service");
		
	}

	@AfterMethod(enabled = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
		System.out.println("Driver closed successfully.");
	}

}
