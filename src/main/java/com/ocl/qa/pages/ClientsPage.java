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

public class ClientsPage extends OCLBase {

	@CacheLookup
	@FindBy(xpath = "//button[contains(text(),\"Add Client\")]")
	WebElement addClientButton;

	@FindBy(css = "[id=\"kt_page_title\"] h1")
	WebElement clientLabelText;

	@FindBy(css = "[placeholder=\"Enter Email\"]")
	WebElement emailInputField;

	@FindBy(css = "[placeholder=\"Enter Company Name\"]")
	WebElement companyNameInputField;

	@FindBy(css = "[placeholder=\"Enter Street Address\"]")
	WebElement streetAddressInputField;

	@FindBy(css = "[placeholder=\"Enter City\"]")
	WebElement cityInputField;

	@FindBy(css = "[placeholder=\"Enter VAT number\"]")
	WebElement vatNumberInputField;

	@FindBy(css = "[placeholder=\"Enter Registration Number\"]")
	WebElement registrationNumberInputField;

	@FindBy(xpath = "//button[@type=\"submit\"]")
	WebElement submitClientDetailsButton;

	@FindBy(xpath = "(//button[@type=\"button\"])[1]")
	WebElement filterButton;

	@FindBy(xpath = "//select[@class='form-select form-select-solid']")
	WebElement filterDropdown;

	@FindBy(xpath = "(//div[@class='menu menu-sub menu-sub-dropdown w-250px w-md-300px show'])[1]/div[3]/div[2]/button[2]")
	WebElement applyFiltersButton;

	@FindBy(xpath = "//table/tbody/tr/td[6]")
	List<WebElement> clientActionButtons;

	@FindBy(xpath = "//div[@data-popper-placement=\"top-end\"]/div[2]")
	WebElement statusChangeButton;

	public ClientsPage() {
		PageFactory.initElements(driver, this);
		oclUtil = new OCLUtil();
	}

	public String gettingClientLabelText() {
		return clientLabelText.getText();

	}

	public void clickingAddClientButton() {
		addClientButton.click();
	}

	public void enteringEmail(String email) {
		emailInputField.sendKeys(oclUtil.getRandomEmail());
	}

	public void enteringCompanyName(String companyName) {
		companyNameInputField.sendKeys(oclUtil.getRandomCompanyName());
	}

	public void enteringStreetAddress(String streetAddress) {
		streetAddressInputField.sendKeys(oclUtil.getRandomStreetAddress());
	}

	public void enteringCity(String city) {
		cityInputField.sendKeys(oclUtil.getRandomCity());
	}

	public void enteringVATNumber(String vatNumber) {
		vatNumberInputField.sendKeys(oclUtil.getRandomVATNumber());
	}

	public void enteringRegistrationNumber(String registrationNumber) {
		registrationNumberInputField.sendKeys(oclUtil.getRandomRegistrationNumber());
	}

	@SuppressWarnings("deprecation")
	public String creatingNewClient() {
		clickingAddClientButton();
		enteringEmail(oclUtil.getRandomEmail());
		enteringCompanyName(oclUtil.getRandomCompanyName());
		enteringStreetAddress(oclUtil.getRandomStreetAddress());
		enteringCity(oclUtil.getRandomCity());
		enteringVATNumber(oclUtil.getRandomVATNumber());
		enteringRegistrationNumber(oclUtil.getRandomRegistrationNumber());
		submitClientDetailsButton.click();

		return companyNameInputField.getAttribute("value");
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
