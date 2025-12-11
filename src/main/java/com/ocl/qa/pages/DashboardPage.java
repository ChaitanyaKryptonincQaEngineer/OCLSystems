package com.ocl.qa.pages;

import java.awt.AWTException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ocl.qa.base.OCLBase;

public class DashboardPage extends OCLBase {

	@FindBy(xpath = "//div[@id='#kt_app_sidebar_menu']/div/a/span[2][contains(text(),'Services')]")
	public WebElement services;

	@FindBy(xpath = "//div[@id='#kt_app_sidebar_menu']/div/a/span[2][contains(text(),'Suppliers')]")
	public WebElement suppliers;

	@FindBy(xpath = "//div[@id='#kt_app_sidebar_menu']/div/a/span[2][contains(text(),'Clients')]")
	public WebElement clients;

	@FindBy(xpath = "//div[@id='#kt_app_sidebar_menu']/div/a/span[2][contains(text(),'Settings')]")
	public WebElement settings;

	@FindBy(xpath = "//div[@id='#kt_app_sidebar_menu']/div/a/span[2][contains(text(),'Rate Cards')]")
	public WebElement rateCards;

	@FindBy(xpath = "//div[@id=\"kt_page_title\"]/h1")
	public WebElement dashboardText;

	public DashboardPage() {
		PageFactory.initElements(driver, this);
	}

	public String gettingDashboardText() {
		return dashboardText.getText();
	}

	// Method to click "Service Management"
	public ServicesPage clickingServices() throws AWTException {
		services.click();
		return new ServicesPage();
	}

	// Method to click "Suppliers"
	public SuppliersPage clickingSuppliers() {
		suppliers.click();
		return new SuppliersPage();
	}

	// Method to click "Clients"
	public ClientsPage clickingClients() throws AWTException {
		clients.click();
		return new ClientsPage();
	}

	public RatecardPage clickingOnRateCards() {
		rateCards.click();
		return new RatecardPage();
	}

	// Method to click "Settings"
	public SettingsPage clickingOnSettings() {
		settings.click();
		return new SettingsPage();
	}

}
