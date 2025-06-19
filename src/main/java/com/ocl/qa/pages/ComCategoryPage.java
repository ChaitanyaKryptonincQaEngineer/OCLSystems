package com.ocl.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.ExcelUtil;
import com.ocl.qa.utils.OCLUtil;

public class ComCategoryPage extends OCLBase {

	@FindBy(xpath = "//button[contains(text(),\"Add Category\")]")
	WebElement addCommodityCategoryButton;

	@FindBy(xpath = "//div[@id=\"kt_page_title\"]/h1")
	WebElement commodityCategoryLabelText;

	@FindBy(css = "[placeholder=\"Enter Category Name\"]")
	WebElement enterCategoryNameTextBox;

	@FindBy(css = "[placeholder=\"Enter Category Code\"]")
	WebElement enterCategoryCodeTextBox;

	@FindBy(xpath = "//div/button[2]/span[contains(text(),\"Submit\")]")
	WebElement submitButton;

	@FindBy(xpath = "(//button[@type=\"button\"])[1]")
	WebElement filterButton;

	@FindBy(xpath = "//select[@class='form-select form-select-solid']")
	WebElement filterDropdown;

	@FindBy(xpath = "(//div[@class='menu menu-sub menu-sub-dropdown w-250px w-md-300px show'])[1]/div[3]/div[2]/button[2]")
	WebElement applyFiltersButton;

	public ComCategoryPage() {

		PageFactory.initElements(driver, this);
		excelUtil = new ExcelUtil(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\ocl\\qa\\testdata\\OCLTestData.xlsx");
		actions = new Actions(driver);
	}

	public String getCommodityCategoryLabelText() {
		return commodityCategoryLabelText.getText();
	}

	public void creatingNewCommodityCategory() {
		addCommodityCategoryButton.click();
		enterCategoryNameTextBox.sendKeys(excelUtil.getCellData("ServicesData", "Commodity Category", 2));
		enterCategoryCodeTextBox.sendKeys(OCLUtil.generatingRandomCode());
		System.out.println("You are clicking on the submit button to create a new commodity category");
//		Actions actions = new Actions(driver);
		actions.moveToElement(submitButton).click().build().perform();
	}

	public void applyingFilters(String str) throws InterruptedException {

		System.out.println("You are inside the clients page to apply filters " + str);
		Actions action = new Actions(driver);
		action.moveToElement(filterButton).click().build().perform();

		Select filterSelect = new Select(filterDropdown);
		filterSelect.selectByVisibleText(str);

		Thread.sleep(2000);
		action.moveToElement(applyFiltersButton).click().build().perform();

	}

}
