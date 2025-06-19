package com.ocl.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.ExcelUtil;
import com.ocl.qa.utils.OCLUtil;

public class CommodityPage extends OCLBase {

	@FindBy(xpath = "//div[@id=\"kt_page_title\"]/h1")
	WebElement commodityLabelText;

	@FindBy(xpath = "//button[contains(text(),\"Add Commodity\")]")
	WebElement addCommodityButton;

	@FindBy(css = "[placeholder=\"Enter Commodity Name\"]")
	WebElement enterCommodityNameTextBox;

	@FindBy(css = "[placeholder=\"Enter Commodity Code\"]")
	WebElement enterCommodityCodeTextBox;

	@FindBy(name = "categoryId")
	WebElement selectCommodityCategoryDropDown;

	@FindBy(xpath = "//div/button[2]/span[contains(text(),\"Submit\")]")
	WebElement submitButton;

	@FindBy(xpath = "(//button[@type=\"button\"])[1]")
	WebElement filterButton;

	@FindBy(xpath = "//select[@class='form-select form-select-solid']")
	WebElement filterDropdown;

	@FindBy(xpath = "(//div[@class='menu menu-sub menu-sub-dropdown w-250px w-md-300px show'])[1]/div[3]/div[2]/button[2]")
	WebElement applyFiltersButton;

	public CommodityPage() {
		PageFactory.initElements(driver, this);
		excelUtil = new ExcelUtil(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\ocl\\qa\\testdata\\OCLTestData.xlsx");

	}

	public String getCommodityLabelText() {
		return commodityLabelText.getText();
	}

	public void clickAddCommodityButton() {
		addCommodityButton.click();
	}

	public void creatingNewCommodity() {
		clickAddCommodityButton();
		enterCommodityNameTextBox.sendKeys(OCLUtil.generatingRandomCode());
		enterCommodityCodeTextBox.sendKeys(excelUtil.getCellData("ServicesData", "Commodity", 8));

		Select selectCategory = new Select(selectCommodityCategoryDropDown);
		selectCategory.selectByVisibleText(excelUtil.getCellData("ServicesData", "Commodity Category", 2));
		submitButton.click();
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
