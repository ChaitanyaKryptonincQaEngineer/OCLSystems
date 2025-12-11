package com.ocl.qa.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.ExcelUtil;
import com.ocl.qa.utils.OCLUtil;

public class ServicesPage extends OCLBase {

	@FindBy(xpath = "//div[@id=\"kt_app_content_container\"]/div/div/div/ul/li")
	List<WebElement> serviceManagementTabs;

	@FindBy(xpath = "//div[@id=\"kt_app_toolbar\"]//h1")
	WebElement servicesLabelText;

	@FindBy(xpath = "//div/button[2]/span[contains(text(),\"Submit\")]")
	WebElement submitButton;

	@FindBy(css = ".react-select__control")
	WebElement serviceDropdown;

	@FindBy(css = ".react-select__control input")
	WebElement serviceInput;

//	@FindBy(css = ".react-select__menu")
//	WebElement serviceDropdownMenu;

	@FindBy(xpath = "//button[contains(text(),\"Add Service\")]")
	WebElement addServiceButton;

	@FindBy(css = "[placeholder=\"Enter Description\"]")
	WebElement serviceDescriptionInput;

	@FindBy(name = "regime")
	WebElement regimeDropdown;

	@FindBy(name = "operation")
	WebElement operationDropdown;

	@FindBy(name = "transportation")
	WebElement transportationDropdown;

	@FindBy(name = "packaging")
	WebElement packagingDropdown;

	@FindBy(name = "currency")
	WebElement currencyDropdown;

	@FindBy(name = "commodityCategory")
	WebElement commodityCategoryDropdown;

	@FindBy(name = "commodity")
	WebElement commodityDropdown;

	@FindBy(xpath = "//button/span[contains(text(),\"Submit\")]")
	WebElement serviceSubmitButton;

	@FindBy(xpath = "(//table/tbody/tr/td[8])[1]")
	WebElement firstActionButton;

	@FindBy(xpath = "(//div/a[contains(text(),\"Line Item\")])[1]")
	WebElement firstLineItemButton;

	@FindBy(xpath = "//button[contains(text(),'Map Service Item')]")
	WebElement mapServiceItemButton;

	@FindBy(css = ".react-select__control")
	WebElement serviceItemDropdown;

	@FindBy(css = ".react-select__control input")
	WebElement serviceItemInput;

	@FindBy(xpath = "//div[contains(text(),'No matching records found')]")
	WebElement noMatchingRecordsFound;

	@FindBy(css = "[class=\"modal-content\"] h2")
	WebElement serviceItemLabelText;

	@FindBy(xpath = "//div[contains(text(),'Grouping')]")
	WebElement groupingLabelText;

	@FindBy(xpath = "//button[contains(text(),'Create Group')]")
	WebElement createGroupButton;

	@FindBy(css = "[placeholder=\"Enter group name\"]")
	WebElement groupNameInput;

	@FindBy(name = "includeInTotal")
	WebElement includeInTotalCheckbox;

	@FindBy(name = "detailInRateCard")
	WebElement detailInRateCardCheckbox;

	// @FindBy(css="[placeholder=\"Enter Code\"]")
//	WebElement 
	public static String categoryName = "";

	public ServicesPage() throws AWTException {
		PageFactory.initElements(driver, this);
		oclUtil = new OCLUtil();
		robot = new Robot();
		excelUtil = new ExcelUtil(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\ocl\\qa\\testdata\\OCLTestData.xlsx");
	}

	public String checkingyouareinsideServicesPage() {
		return servicesLabelText.getText();

	}

	public CommodityPage clickingOnCommodityTab() {
		for (WebElement tab : serviceManagementTabs) {
			if (tab.getText().equalsIgnoreCase("Commodity")) {
				tab.click();
				break;
			}
		}

		return new CommodityPage();
	}

	public ComCategoryPage clickingOnCommodityCategoryTab() throws InterruptedException {
		for (WebElement tab : serviceManagementTabs) {
			if (tab.getText().equalsIgnoreCase("Commodity Category")) {
				tab.click();
				break;
			}
		}

		Thread.sleep(2000);

		return new ComCategoryPage();

	}

	public PackagingPage clickingOnPackagingTab() {
		for (WebElement tab : serviceManagementTabs) {
			if (tab.getText().equalsIgnoreCase("Packaging")) {
				tab.click();
				break;
			}
		}

		return new PackagingPage();
	}

	public ServiceItemPage clickingOnServiceItemTab() {
		System.out.println("You are inside the Service Item page");
		for (WebElement tab : serviceManagementTabs) {
			if (tab.getText().equalsIgnoreCase("Service Item")) {
				System.out.println(tab.getText());
				System.out.println("You are clicking on Service Item tab");
				tab.click();
				break;
			}
		}

		return new ServiceItemPage();

	}

	@SuppressWarnings("static-access")
	public void clickingOnBusinessSegmentDropdown() {

		serviceDropdown.click();
		oclUtil.waitingForElementToBeVisible(serviceInput);
		String value = "Agency";
		serviceInput.sendKeys(value);

		// Add a wait to ensure the options are loaded
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // Replace with explicit wait if needed

		String dynamicXPath = "//div[contains(@class, 'react-select__option') and text()='" + value + "']";

		WebElement option = driver.findElement(By.xpath(dynamicXPath));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
		option.click();

	}

	public void creatingNewService() throws InterruptedException {

		clickingOnBusinessSegmentDropdown();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		addServiceButton.click();
		serviceDescriptionInput
				.sendKeys(excelUtil.getCellData("ServicesData", "Service Description", OCLUtil.gettingRandomNumber()));

		Select regimeSelect = new Select(regimeDropdown);
		regimeSelect.selectByVisibleText(excelUtil.getCellData("ServicesData", "Regime", 2));

		Select operationSelect = new Select(operationDropdown);
		operationSelect.selectByVisibleText(excelUtil.getCellData("ServicesData", "Operations", 2));

		Select transportationSelect = new Select(transportationDropdown);
		transportationSelect.selectByVisibleText(excelUtil.getCellData("ServicesData", "Transportation", 3));

		Select packagingSelect = new Select(packagingDropdown);

		packagingSelect
				.selectByVisibleText(excelUtil.getCellData("ServicesData", "Packaging", OCLUtil.gettingRandomNumber()));

		Select currencySelect = new Select(currencyDropdown);
		currencySelect.selectByVisibleText("Mozambican Metical");

		Select commodityCategorySelect = new Select(commodityCategoryDropdown);
		commodityCategorySelect.selectByVisibleText(excelUtil.getCellData("ServicesData", "Commodity Category", 4));

		Thread.sleep(1000);
		Select commoditySelect = new Select(commodityDropdown);
		commoditySelect.selectByVisibleText(excelUtil.getCellData("ServicesData", "Commodity", 2));

		OCLUtil.clickingOnElementUsingActions(serviceSubmitButton);
		
		
		
	}

	public void clickingOnServiceManagementTab() {

		clickingOnBusinessSegmentDropdown();

		firstActionButton.click();
		firstLineItemButton.click();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		mapServiceItemButton.click();

		serviceDropdown.click();

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			OCLUtil.clickingEnterButtonInKeyboard();

			serviceItemLabelText.click();

		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		OCLUtil.clickingOnElementUsingActions(submitButton);
	}

	public void creatingNewGroup() throws InterruptedException {
		clickingOnBusinessSegmentDropdown();

		firstActionButton.click();
		firstLineItemButton.click();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		OCLUtil.waitingForElementToBeVisible(groupingLabelText);
		groupingLabelText.click();

		createGroupButton.click();

		groupNameInput.sendKeys(OCLUtil.generatingRandomCode());
		;

		if (!includeInTotalCheckbox.isSelected()) {
			includeInTotalCheckbox.click();
		}
		if (!detailInRateCardCheckbox.isSelected()) {
			detailInRateCardCheckbox.click();
		}

		serviceDropdown.click();

		try {
			OCLUtil.clickingEnterButtonInKeyboard();

			serviceItemLabelText.click();

		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		Thread.sleep(2000);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", serviceSubmitButton);

	}
}
