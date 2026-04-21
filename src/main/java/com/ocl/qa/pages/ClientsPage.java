package com.ocl.qa.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.OCLUtil;

public class ClientsPage extends OCLBase {

	// Locator: "Add Client" button - opens the form to create a new client
	@CacheLookup
	@FindBy(xpath = "//button[contains(text(),\"Add Client\")]")
	WebElement addClientButton;

	// Locator: Page header text for clients page
	@FindBy(css = "[id=\"kt_page_title\"] h1")
	WebElement clientLabelText;

	// Locator: Company name input field in add/edit client form
	@FindBy(css = "[placeholder=\"Enter Company Name\"]")
	WebElement companyNameInputField;

	// Locator: Email input field for contact email
	@FindBy(css = "[placeholder=\"Enter Email Address\"]")
	WebElement emailInputField;

	// Locator: Telephone number input field
	@FindBy(css = "[placeholder=\"Enter Telephone Number\"]")
	WebElement telephoneNumberInputField;

	// Locator: Street address input field
	@FindBy(css = "[placeholder=\"Enter Street Address\"]")
	WebElement streetAddressInputField;

	// Locator: Action dropdown/button for the latest client row (row 2)
	@FindBy(xpath = "//table/tbody/tr[2]/td[5]/a")
	WebElement latestClientActionButton;

	// Locator: City input field
	@FindBy(css = "[placeholder=\"Enter City\"]")
	WebElement cityInputField;

	// Locator: VAT number input field
	@FindBy(css = "[placeholder=\"Enter VAT number\"]")
	WebElement vatNumberInputField;

	// Locator: Registration number input field
	@FindBy(css = "[placeholder=\"Enter Registration Number\"]")
	WebElement registrationNumberInputField;

	// Locator: Submit button for client form
	@FindBy(xpath = "//button[@type=\"submit\"]")
	WebElement submitClientDetailsButton;

	// Locator: Filter button on clients listing
	@FindBy(xpath = "(//button[@type=\"button\"])[1]")
	WebElement filterButton;

	// Locator: Dropdown used to select filter criteria
	@FindBy(xpath = "//select[@class='form-select form-select-solid']")
	WebElement filterDropdown;

	// Locator: Apply filters button inside filter dropdown
	@FindBy(xpath = "(//div[@class='menu menu-sub menu-sub-dropdown w-250px w-md-300px show'])[1]/div[3]/div[2]/button[2]")
	WebElement applyFiltersButton;

	// Locator: List of action cells in the clients table (column 6)
	@FindBy(xpath = "//table/tbody/tr/td[6]")
	List<WebElement> clientActionButtons;

	// Locator: Status change button in popover/menu
	@FindBy(xpath = "//div[@data-popper-placement=\"top-end\"]/div[2]")
	WebElement statusChangeButton;

	// Locator: Client type dropdown control (react-select wrapper)
	@FindBy(css = "div.css-13e5tqt-control")
	WebElement clientTypeDropDown;

	// Locator: Input inside client type react-select for typing/selecting options
	@FindBy(css = ".react-select__control input")
	WebElement clientTypeInput;

	public ClientsPage() throws AWTException {
		PageFactory.initElements(driver, this);
		oclUtil = new OCLUtil();
		robot = new Robot();
	}

	/**
	 * Returns the clients page header text.
	 * 
	 * @return visible header text for the clients page
	 */
	public String gettingClientLabelText() {
		return clientLabelText.getText();

	}

	/**
	 * Clicks the "Add Client" button to open the new client form.
	 */
	public void clickingAddClientButton() {
		addClientButton.click();
	}

	/**
	 * Enters a contact email into the email field. Uses a random test email by
	 * default.
	 * 
	 * @param email unused parameter (method uses OCLUtil to generate an email)
	 */
	public void enteringContactEmail(String email) {
		emailInputField.sendKeys(oclUtil.getRandomEmail());
	}

	/**
	 * Enters a company name into the company name field. Uses a random company name
	 * by default.
	 * 
	 * @param companyName unused parameter (method uses OCLUtil to generate a
	 *                    company name)
	 */
	public void enteringCompanyName(String companyName) {
		companyNameInputField.sendKeys(oclUtil.getRandomCompanyName());
	}

	/**
	 * Enters a telephone number into the telephone input field.
	 * 
	 * @param telephoneNumber telephone number to type
	 */
	public void enteringTelephoneNumber(String telephoneNumber) {
		telephoneNumberInputField.sendKeys(telephoneNumber);
	}

	/**
	 * Enters a street address into the street address input field.
	 * 
	 * @param streetAddress unused parameter (method uses OCLUtil to generate an
	 *                      address)
	 */
	public void enteringStreetAddress(String streetAddress) {
		streetAddressInputField.sendKeys(oclUtil.getRandomStreetAddress());
	}

	/**
	 * Enters a city into the city input field.
	 * 
	 * @param city unused parameter (method uses OCLUtil to generate a city)
	 */
	public void enteringCity(String city) {
		cityInputField.sendKeys(oclUtil.getRandomCity());
	}

	/**
	 * Enters a VAT number into the VAT input field.
	 * 
	 * @param vatNumber unused parameter (method uses OCLUtil to generate a VAT
	 *                  number)
	 */
	public void enteringVATNumber(String vatNumber) {
		vatNumberInputField.sendKeys(oclUtil.getRandomVATNumber());
	}

	/**
	 * Enters a registration number into the registration input field.
	 * 
	 * @param registrationNumber unused parameter (method uses OCLUtil to generate a
	 *                           registration number)
	 */
	public void enteringRegistrationNumber(String registrationNumber) {
		registrationNumberInputField.sendKeys(oclUtil.getRandomRegistrationNumber());
	}

	/**
	 * Clicks the action dropdown for the latest client and selects the given
	 * action.
	 * 
	 * @param actionOption visible text of the action to click (e.g., "View",
	 *                     "Disable")
	 */
	public void clickingOnActionOptions(String actionOption) {
		latestClientActionButton.click();
		latestClientActionButton.findElement(By.xpath("following::a[normalize-space()='" + actionOption + "'][1]"))
				.click();
	}

	/**
	 * Convenience method to open the "View" action for the latest client.
	 */
	public void clickingLatestClientActionButtonToView() {
		clickingOnActionOptions("View");
	}

	/**
	 * Convenience method to open the "Assign Users" action for the latest client.
	 */
	public void clickingLatestClientActionButtonToAssignUsers() {
		clickingOnActionOptions("Assign Users");
	}

	/**
	 * Convenience method to open the "Disable" action for the latest client.
	 */
	public void clickingLatestClientActionButtonToDisable() {
		clickingOnActionOptions("Disable");
	}

	/**
	 * Convenience method to open the "Enable" action for the latest client.
	 */
	public void clickingLatestClientActionButtonToEnable() {
		clickingOnActionOptions("Enable");
	}

	@SuppressWarnings("deprecation")
	/**
	 * Creates a new client using form fields and returns the company name value
	 * after creation.
	 * 
	 * @return the value entered in the company name field
	 */
	public String creatingNewClient() throws InterruptedException {
		clickingAddClientButton();
		selectingClientType();
		enteringCompanyName(oclUtil.getRandomCompanyName());
		enteringContactEmail(oclUtil.getRandomEmail());
		enteringTelephoneNumber("123456569");
		submitClientDetailsButton.click();
		return companyNameInputField.getAttribute("value");
	}

	/**
	 * Opens client type dropdown and performs a tab to select the default client
	 * type.
	 */
	public void selectingClientType() throws InterruptedException {
		clientTypeDropDown.click();
		Thread.sleep(2000);
		oclUtil.pressingTabButton();
	}

	/**
	 * Applies filters on the clients listing using the provided visible filter
	 * text.
	 * 
	 * @param str visible text of the filter option to select
	 */
	public void applyingFilters(String str) throws InterruptedException {
		System.out.println("You are inside the clients page to apply filters" + str);
		Actions action = new Actions(driver);
		action.moveToElement(filterButton).click().build().perform();
		Select filterSelect = new Select(filterDropdown);
		filterSelect.selectByVisibleText(str);
		Thread.sleep(2000);
		action.moveToElement(applyFiltersButton).click().build().perform();
	}

	public void verifyingTheClient() {
		clickingLatestClientActionButtonToView();
	}

}