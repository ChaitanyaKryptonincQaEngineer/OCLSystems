package com.ocl.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.OCLUtil;

public class LoginPage extends OCLBase {

	@FindBy(css = "[type=\"email\"]")
	WebElement loginEmail;

	@FindBy(css = "[type=\"password\"]")
	WebElement loginPassword;

	@FindBy(xpath = "//button[@type=\"submit\"]")
	WebElement detailsSbmtBtn;

	public LoginPage() {
		PageFactory.initElements(driver, this);
		System.out.println("LoginPage constructor called, driver initialized: " + driver);

	}

	public void gotoURL() {
		driver.get("https://ocl.creatoro.in/auth/login");
	}

	public void enteringLoginDetails(String email, String password) {
		if (driver == null) {
			System.out.println("Driver is not initialized. Please initialize the driver before using this method.");
			return;
		}
		loginEmail.sendKeys(email);
		loginPassword.sendKeys(password);

	}

	public String loginPageTitle() {

		return driver.getTitle();
	}

	public DashboardPage submittingLoginDetails() {
		detailsSbmtBtn.click();
		return new DashboardPage();
	}

}
