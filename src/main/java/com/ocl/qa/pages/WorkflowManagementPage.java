package com.ocl.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ocl.qa.base.OCLBase;

public class WorkflowManagementPage extends OCLBase {

	@FindBy(xpath = "//ul/li/a[contains(text(),\"Client Type\")]")
	WebElement clientTypeTab;

	@FindBy(xpath = "(//ul/li/a[contains(text(),\"Client Workflow\")])[1]")
	WebElement clientWorkFlowTypeTab;

	@FindBy(xpath = "//ul/li/a[contains(text(),\"Client Workflow Fields\")]")
	WebElement clientWorkFlowFieldsTab;

	public WorkflowManagementPage() {

		PageFactory.initElements(driver, this);
	}

	public ClientTypePage clickingOnClientTypeTab() {
		clientTypeTab.click();
		return new ClientTypePage();
	}

	public ClientWorkFlowTypePage clickingOnClientWorkFlowTypeTab() {
		clientWorkFlowTypeTab.click();
		return new ClientWorkFlowTypePage();
	}

	public ClientWorkFlowFieldsPage clickingOnClientWorkFlowFieldsTab() {
		clientWorkFlowFieldsTab.click();
		return new ClientWorkFlowFieldsPage();
	}
	
	

}
