package com.ocl.qa.pages;

import java.awt.AWTException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.OCLUtil;

public class TaxSetupPage extends OCLBase {

	@FindBy(xpath = "//button[contains(text(),\"Add Tax\")]")
	WebElement addTaxButton;

	@FindBy(css = "[placeholder=\"Enter Tax Name\"]")
	static WebElement taxNameInput;

	@FindBy(xpath = "//button/span[contains(text(),'Submit')]")
	WebElement taxSubmitButton;

	@FindBy(xpath = "//div[@id=\"kt_page_title\"]/h1")
	WebElement taxSetupPageTitle;

	@FindBy(xpath = "(//table/tbody/tr/td[3]/div/a)[1]")
	static WebElement firstAction;

	@FindBy(xpath = "(//table/tbody/tr/td[4]/div/a)[1]")
	static WebElement taxRateFirstAction;

	@FindBy(xpath = "(//div/div[contains(@class, 'px-3')]/a[contains(text(), 'Edit')])[1]")
	static WebElement editTaxNameLink;

	@FindBy(xpath = "(//div/div[contains(@class, 'px-3')]/a[contains(text(), 'Manage Tax History')])[1]")
	static WebElement manageTaxHistoryLink;

	@FindBy(xpath = "//button[contains(text(),'Add Tax Rate')]")
	static WebElement addTaxRateButton;

	@FindBy(css = "[placeholder=\"Enter Tax Rate\"]")
	static WebElement taxRateInput;

	@FindBy(css = "[placeholder=\"yyyy-mm-dd\"]")
	static WebElement effectiveDateInput;

	@FindBy(xpath = "//button/span[contains(text(),'Submit')]")
	static WebElement taxRateSubmitButton;

	@FindBy(xpath = "(//table/tbody/tr/td[1])[1]")
	static WebElement firstTaxName;

	@FindBy(xpath = "(//table/tbody/tr/td[2])[1]")
	static WebElement firstTaxRate;

	public TaxSetupPage() {
		PageFactory.initElements(driver, this);
	}

	public String getAddTaxButtonText() {
		return addTaxButton.getText();
	}

	public void clickAddTaxButton() {
		addTaxButton.click();
	}

	public void enterTaxName(String taxName) {
		taxNameInput.sendKeys(taxName);
	}

	public void creatingNewTax() {
		clickAddTaxButton();
		enterTaxName(OCLUtil.getRandomTax());
		OCLUtil.clickingOnElementUsingActions(taxSubmitButton);
		System.out.println("New tax created with name: " + OCLUtil.getRandomTax());
	}

	public static void clickingOnAction() {
		firstAction.click();
	}

	public static void clickingOnTaxRateAction() {
		taxRateFirstAction.click();
	}

	public static void managingTax() throws InterruptedException, AWTException {

		goingInsideManageTaxHistory();
		addTaxRateButton.click();
		taxRateInput.sendKeys(OCLUtil.gettingRandomTaxRate());
		effectiveDateInput.sendKeys(OCLUtil.gettingRandomDate());
		OCLUtil.clickingEnterButtonInKeyboard();
		OCLUtil.clickingOnElementUsingActions(taxRateSubmitButton);

	}

	@SuppressWarnings("deprecation")
	public static void editingTaxRate() throws InterruptedException {
		goingInsideManageTaxHistory();
		
		clickingOnTaxRateAction();
		editTaxNameLink.click();
		String oldValue = taxRateInput.getAttribute("value");
		System.out.println("Old Value: " + oldValue);
		System.out.println("You are inside the Edit Tax Rate page and clearing the text");
		taxRateInput.sendKeys(Keys.chord(Keys.CONTROL, "a")); // Select all text
		taxRateInput.sendKeys(Keys.DELETE); // Clear selected text
		String newTaxRate = OCLUtil.gettingRandomTaxRate();
		taxRateInput.sendKeys(newTaxRate);

		taxRateSubmitButton.click();
		Thread.sleep(2000);
		String updatedTaxRate = firstTaxRate.getText().trim();

		System.out.println("Updated Tax Rate: " + updatedTaxRate);
		Assert.assertNotEquals(oldValue, updatedTaxRate, "Tax rate updated successfully");

	}

	@SuppressWarnings("deprecation")
	public static void editingTaxname() throws InterruptedException {
		clickingOnAction();
		editTaxNameLink.click();

		String oldValue = taxNameInput.getAttribute("value");
		System.out.println("Old Value: " + oldValue);

		System.out.println("You are inside the Edit Tax Name page and clearing the text");
		taxNameInput.sendKeys(Keys.chord(Keys.CONTROL, "a")); // Select all text
		taxNameInput.sendKeys(Keys.DELETE); // Clear selected text

		// Enter new random tax name
		String newTaxName = OCLUtil.getRandomTax();
		taxNameInput.sendKeys(newTaxName);
		taxRateSubmitButton.click();
		;
		Thread.sleep(2000);
		String newValue = firstTaxName.getText().trim();
		System.out.println("Updated Tax Name: " + newValue);
		Assert.assertNotEquals(oldValue, newValue, "Tax name updated successfully");
	}

	public static void goingInsideManageTaxHistory() throws InterruptedException {
		clickingOnAction();
		manageTaxHistoryLink.click();
		Thread.sleep(2000);
		System.out.println("You are inside the Manage Tax History page");
		OCLUtil.waitingForElementToBeVisible(addTaxRateButton);
	}

	

	public String getTaxSetupPageTitle() {
		return taxSetupPageTitle.getText();
	}
}
