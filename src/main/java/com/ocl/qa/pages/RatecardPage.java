package com.ocl.qa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.OCLUtil;

public class RatecardPage extends OCLBase {

	@FindBy(xpath = "//button[contains(text(),'Add Rate Card')]")
	WebElement addRateCardButton;

	@FindBy(css = ".react-select__control")
	List<WebElement> RatecardDropdown;

	@FindBy(css = ".react-select__control input")
	List<WebElement> RatecardInput;

	public RatecardPage() {

		PageFactory.initElements(driver, this);
		oclUtil = new OCLUtil();
	}

	public void selectingBusinessSegment() {

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		addRateCardButton.click();
		oclUtil.waitingForElementsToBeVisible(RatecardDropdown);

		RatecardDropdown.get(0).click();
		oclUtil.waitingForElementToBeVisible(RatecardInput.get(0));
		String value = prop.getProperty("businessSegment");
		RatecardInput.get(0).sendKeys(value);

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String dynamicXPath = "//div[contains(@class, 'react-select__option') and text()='" + value + "']";

		WebElement option = driver.findElement(By.xpath(dynamicXPath));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
		option.click();
	}
	
	public void selectingService() {
		
		
		RatecardDropdown.get(1).click();
		oclUtil.waitingForElementToBeVisible(RatecardInput.get(0));
		
	}
}
