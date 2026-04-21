package com.ocl.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ocl.qa.base.OCLBase;

public class SettingsPage extends OCLBase {

	@FindBy(xpath = "//a[contains(text(), \"User Management\")]")
	WebElement userManagementLink;

	@FindBy(xpath = "//a[contains(text(), \"Tax Setup\")]")
	WebElement taxSetupLink;

	@FindBy(xpath = "//a[contains(text(), \"Currency Management\")]")
	WebElement currencyManagementLink;

	@FindBy(xpath = "//a[contains(text(), \"Currency Rate Management\")]")
	WebElement currencyRateManagementLink;

	@FindBy(xpath = "//a[contains(text(), \"Client\")]")
	WebElement clientWorkFlowManagementLink;

	public SettingsPage() {

		PageFactory.initElements(driver, this);
	}

	public UserManagementPage clickingOnUserManagement() {
		userManagementLink.click();
		return new UserManagementPage();
	}

	public TaxSetupPage clickingOnTaxSetup() {
		taxSetupLink.click();
		return new TaxSetupPage();
	}

	public CurrencyManagementPage clickCurrencyManagement() {
		currencyManagementLink.click();
		return new CurrencyManagementPage();
	}

	public CurrencyRateManagementPage clickCurrencyRateManagement() {
		currencyRateManagementLink.click();
		return new CurrencyRateManagementPage();
	}

	public WorkflowManagementPage clickingOnWorkflowManagement() {
		clientWorkFlowManagementLink.click();
		return new WorkflowManagementPage();
	}

}
