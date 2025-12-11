package com.ocl.qa.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.RandomDataGenerator;

public class ClientTypePage extends OCLBase {

	@FindBy(xpath = "//div/h1[contains(text(),'Client Type List')]")
	WebElement clientTypePageHeader;

	@FindBy(xpath = "//button[contains(text(),'Add Client Type')]")
	WebElement addClientTypeBtn;

	@FindBy(xpath = "//input[@placeholder=\"Enter Name\"]")
	WebElement clientTypeName;

	@FindBy(xpath = "//input[@placeholder=\"Enter Code\"]")
	WebElement clientTypeCode;

	@FindBy(xpath = "//button[@type='submit' and contains(.,'Submit')]")
	WebElement submitBtn;
	
	@FindBy(xpath="//table/tbody/tr/td[1]")
	public List<WebElement> clientTypeNamesList;

	RandomDataGenerator dataGenerator = new RandomDataGenerator();

	public ClientTypePage() {
		PageFactory.initElements(driver, this);
	}

	public String getClientTypePageTitle() {
		return clientTypePageHeader.getText();
	}

	public void clickingOnAddClientTypeBtn() {
		addClientTypeBtn.click();
	}

	public String enteringClientTypeName(String name) {
		clientTypeName.sendKeys(name);
		String typeName = clientTypeName.getAttribute("value");
		return typeName;
	}

	public void enteringClientTypeCode(String code) {
		clientTypeCode.sendKeys(code);
	}

	public void clickingOnSubmitBtn() {
		submitBtn.click();
	}

	public String creatingNewClientType() {
		clickingOnAddClientTypeBtn();
		String name = enteringClientTypeName(dataGenerator.generatingRandomClientTypeName());
		enteringClientTypeCode(dataGenerator.generatingRandomClientTypeCode());
		clickingOnSubmitBtn();

		return name;
	}

}
