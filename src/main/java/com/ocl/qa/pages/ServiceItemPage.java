package com.ocl.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.ExcelUtil;
import com.ocl.qa.utils.OCLUtil;

public class ServiceItemPage extends OCLBase {

	@FindBy(xpath = "//button[contains(text(),\"Add Service Item\")]")
	WebElement addServiceItemButton;

	@FindBy(xpath = "//div[@id=\"kt_page_title\"]/h1")
	WebElement serviceItemLabelText;

	@FindBy(css = "[placeholder=\"Enter Code\"]")
	WebElement enterServiceItemCodeTextBox;

	@FindBy(css = "[placeholder=\"Enter Description\"]")
	WebElement enterServiceItemDescriptionTextBox;

	@FindBy(css = "[placeholder=\"Enter Unit\"]")
	WebElement enterServiceItemUnitTextBox;

	@FindBy(css = "[placeholder=\"Enter Benchmark Cost\"]")
	WebElement enterServiceItemBenchmarkCostTextBox;

	@FindBy(css = "[placeholder=\"Enter Markup Cost\"]")
	WebElement enterServiceItemMarkupCostTextBox;

	@FindBy(xpath = "//div[@id=\"react-select-2-placeholder\"][contains(text(),'Select Markup Type')]")
	WebElement selectMarkupTypeDropDown;

	@FindBy(xpath = "//div[@id=\"react-select-3-placeholder\"][contains(text(),'Select a currency')]")
	WebElement selectCurrencyDropDown;

	@FindBy(xpath = "//div[@id=\"react-select-4-placeholder\"][contains(text(),'Select Tax')]")
	WebElement selectTaxDropDown;

	@FindBy(xpath = "//button/span[contains(text(),\"Submit\")]")
	WebElement submitButton;

	@FindBy(xpath = "(//button[@type=\"button\"])[1]")
	WebElement filterButton;

	@FindBy(xpath = "//select[@class='form-select form-select-solid']")
	WebElement filterDropdown;

	@FindBy(xpath = "(//div[@class='menu menu-sub menu-sub-dropdown w-250px w-md-300px show'])[1]/div[3]/div[2]/button[2]")
	WebElement applyFiltersButton;

	public ServiceItemPage() {
		PageFactory.initElements(driver, this);
		excelUtil = new ExcelUtil(System.getProperty("user.dir") + "\\src\\main\\java\\com\\ocl\\qa\\testdata\\OCLTestData.xlsx");
	}

	public void clickingOnAddServiceItemButton() {
		addServiceItemButton.click();
	}

	public String userIsOnServiceItemPage() {
		return serviceItemLabelText.getText();
	}

	public void creatingaNewServiceItem() throws InterruptedException {
		clickingOnAddServiceItemButton();
		enterServiceItemCodeTextBox.sendKeys(OCLUtil.generatingRandomCode()); // Generating a random code for the
																				// service item
		System.out.println("You are entierng the data from the excel data");
		enterServiceItemDescriptionTextBox.sendKeys(excelUtil.getCellData("ServicesData", "Service item list", 4)); // Assuming

		System.out.println("Excel data " + excelUtil.getCellData("ServicesData", "Service item list", 4));
		enterServiceItemUnitTextBox.sendKeys("Unit");
		enterServiceItemBenchmarkCostTextBox.sendKeys("100.00");
		enterServiceItemMarkupCostTextBox.sendKeys("10.00");

		OCLUtil.pressingTabButton();
		OCLUtil.pressingDownArrowButton();
		OCLUtil.pressingEnterButton();

		OCLUtil.pressingTabButton();
		OCLUtil.pressingDownArrowButton();
		OCLUtil.pressingEnterButton();

		OCLUtil.pressingTabButton();
		OCLUtil.pressingDownArrowButton();
		OCLUtil.pressingEnterButton();

		Thread.sleep(1000); // Adding a sleep to ensure the dropdown selections are made before submitting
		OCLUtil.clickingOnElementUsingActions(submitButton);
	}

	public void applyingFilters(String str) throws InterruptedException {

		System.out.println("You are inside the clients page to apply filters" + str);
		Actions action = new Actions(driver);
		action.moveToElement(filterButton).click().build().perform();

		Select filterSelect = new Select(filterDropdown);
		filterSelect.selectByVisibleText(str);

		Thread.sleep(2000);
		action.moveToElement(applyFiltersButton).click().build().perform();

	}

}
