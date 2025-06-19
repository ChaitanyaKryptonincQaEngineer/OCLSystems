package com.ocl.qa.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.OCLUtil;

public class CurrencyManagementPage extends OCLBase {

	@FindBy(xpath = "//button[contains(text(),'Add Currency')]")
	WebElement addCurrencyButton;

	@FindBy(css = "[id=\"kt_page_title\"] h1")
	WebElement currencyManagementHeader;

	@FindBy(xpath = "//button/span")
	WebElement submitButton;

	@FindBy(xpath = "(//table/tbody/tr/td[2])[1]")
	WebElement firstCurrencyName;

	@FindBy(css = ".css-1yb7u2-control")
	WebElement currencyDropdown;

	@FindBy(css = ".css-1yb7u2-control input")
	WebElement currencyInput;

	@FindBy(css = ".react-select__menu")
	WebElement serviceDropdownMenu;
	
	@FindBy(xpath = "(//button[@type=\"button\"])[1]")
	WebElement filterButton;

	@FindBy(xpath = "//select[@class='form-select form-select-solid']")
	WebElement filterDropdown;

	@FindBy(xpath = "(//div[@class='menu menu-sub menu-sub-dropdown w-250px w-md-300px show'])[1]/div[3]/div[2]/button[2]")
	WebElement applyFiltersButton;


	public CurrencyManagementPage() {
		PageFactory.initElements(driver, this);
	}

	public String userInsideCurrencyManagementPage() {

		return currencyManagementHeader.getText();
	}

	public void addingNewCurrency() throws InterruptedException {
		addCurrencyButton.click();
		currencyDropdown.click();

		String value = "Afghan Afghani"; // Replace with the desired currency name
		currencyInput.sendKeys(value);

		// Wait briefly to allow React Select to populate the options
		Thread.sleep(500); // Replace with WebDriverWait if needed

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Wait for any option to load
		List<WebElement> options = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@role='option']")));

		for (WebElement opt : options) {
			System.out.println("Found option: " + opt.getText());
			if (opt.getText().contains(value)) {
				opt.click();
				break;
			}
		}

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
