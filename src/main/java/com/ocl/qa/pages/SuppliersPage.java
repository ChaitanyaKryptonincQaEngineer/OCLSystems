package com.ocl.qa.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.OCLUtil;

public class SuppliersPage extends OCLBase  {
	@CacheLookup
	@FindBy(xpath = "//button[contains(text(),\"Add Supplier\")]")
	WebElement addSupplierButton;

	@FindBy(css = "[id=\"kt_page_title\"] h1")
	WebElement supplierLabelText;

	@FindBy(css = "[placeholder=\"Enter Email\"]")
	WebElement supplierEmailInputField;

	@FindBy(css = "[placeholder=\"Enter Company Name\"]")
	WebElement supplierCompanyNameInputField;

	@FindBy(css = "[placeholder=\"Enter Street Address\"]")
	WebElement supplierStreetAddressInputField;

	@FindBy(css = "[placeholder=\"Enter City\"]")
	WebElement supplierCityInputField;

	@FindBy(css = "[placeholder=\"Enter VAT number\"]")
	WebElement supplierVatNumberInputField;

	@FindBy(css = "[placeholder=\"Enter Registration Number\"]")
	WebElement supplierRegistrationNumberInputField;

	@FindBy(xpath = "//button[@type=\"submit\"]")
	WebElement submitSupplierDetailsButton;

	@FindBy(xpath = "(//button[@type=\"button\"])[1]")
	WebElement filterButton;

	@FindBy(xpath = "//select[@class='form-select form-select-solid']")
	WebElement filterDropdown;

	@FindBy(xpath = "(//div[@class='menu menu-sub menu-sub-dropdown w-250px w-md-300px show'])[1]/div[3]/div[2]/button[2]")
	WebElement applyFiltersButton;

	@FindBy(xpath = "//table/tbody/tr/td[6]")
	List<WebElement> supplierActionButtons;

	@FindBy(xpath = "//div[@data-popper-placement=\"top-end\"]/div[2]")
	WebElement statusChangeButton;

	public SuppliersPage() {
		PageFactory.initElements(driver, this);
		oclUtil = new OCLUtil();
	}

	public String gettingSupplierLabelText() {
		return supplierLabelText.getText();
	}

	public void clickingAddSupplierButton() {
		addSupplierButton.click();
	}

	public void enteringEmail(String email) {
		supplierEmailInputField.sendKeys(oclUtil.getRandomEmail());
	}

	public void enteringCompanyName(String companyName) {
		supplierCompanyNameInputField.sendKeys(oclUtil.getRandomCompanyName());
	}

	public void enteringStreetAddress(String streetAddress) {
		supplierStreetAddressInputField.sendKeys(oclUtil.getRandomStreetAddress());
	}

	public void enteringCity(String city) {
		supplierCityInputField.sendKeys(oclUtil.getRandomCity());
	}

	public void enteringVATNumber(String vatNumber) {
		supplierVatNumberInputField.sendKeys(oclUtil.getRandomVATNumber());
	}

	public void enteringRegistrationNumber(String registrationNumber) {
		supplierRegistrationNumberInputField.sendKeys(oclUtil.getRandomRegistrationNumber());
	}

	@SuppressWarnings("deprecation")
	public String creatingNewSupplier() {
		clickingAddSupplierButton();
		enteringEmail(oclUtil.getRandomEmail());
		enteringCompanyName(oclUtil.getRandomCompanyName());
		enteringStreetAddress(oclUtil.getRandomStreetAddress());
		enteringCity(oclUtil.getRandomCity());
		enteringVATNumber(oclUtil.getRandomVATNumber());
		enteringRegistrationNumber(oclUtil.getRandomRegistrationNumber());
		submitSupplierDetailsButton.click();

		return supplierCompanyNameInputField.getAttribute("value");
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
