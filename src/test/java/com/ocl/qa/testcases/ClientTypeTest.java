package com.ocl.qa.testcases;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.pages.LoginPage;

public class ClientTypeTest extends OCLBase {

	@BeforeMethod
	public void setUp() {
		driverIntialization();
		softAssert = new SoftAssert();
		loginPage = new LoginPage();
		loginPage.enteringLoginDetails(prop.getProperty("mainUsername"), prop.getProperty("mainPassword"));
		dashboardPage = loginPage.submittingLoginDetails();
		settingsPage = dashboardPage.clickingOnSettings();
		workflowManagementPage = settingsPage.clickingOnWorkflowManagement();
		clientTypePage = workflowManagementPage.clickingOnClientTypeTab();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test(enabled = false)
	public void verifyYouareinsideClientTypePage() {
		System.out.println("You are inside the Client Type page");
		String clientTypePageTitle = clientTypePage.getClientTypePageTitle();
		System.out.println("Client Type Page Title: " + clientTypePageTitle);
		softAssert.assertEquals(clientTypePageTitle, "Client Type List", "Client Type page title does not match");
	}

	@Test
	public void verifyuserabletoAddNewClientType() {
		List<WebElement> clientNameData = clientTypePage.clientTypeNamesList;
		System.out.println(clientNameData.size());
		String lastCreatedValue = clientTypePage.creatingNewClientType();
		boolean flag = false;
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for (WebElement ele : clientNameData) {
			if (ele.getText().trim().equals(lastCreatedValue.trim())) {
				System.out.println(ele.getText());
				flag = true;
				break;
			}
		}

		Assert.assertTrue(flag, "New Client Type is not created");
	}
	
	

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
