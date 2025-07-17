package com.ocl.qa.pages;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ocl.qa.base.OCLBase;
import com.ocl.qa.utils.ExcelUtil;
import com.ocl.qa.utils.OCLUtil;

public class UserManagementPage extends OCLBase {

	@FindBy(xpath = "//div[@id=\"kt_page_title\"]/h1")
	WebElement userManagementPageTitle;

	@FindBy(xpath = "//div[@id=\"kt_app_content_container\"]/div/div/ul/li/a[contains(text(), 'Roles')]")
	WebElement rolesLink;

	@FindBy(xpath = "//button[contains(text(),\"Add Role\")]")
	WebElement addRoleButton;

	@FindBy(css = "[placeholder=\"Enter Role Name\"]")
	WebElement roleNameInput;

	@FindBy(css = "[name=\"usertype\"]")
	WebElement userTypeDropdown;

	@FindBy(css = "[name=\"usertype\"]")
	WebElement serviceDropdown;

	@FindBy(xpath = "//button/span")
	WebElement roleSaveButton;

	private Map<String, String> sectionXPathMap;

	public UserManagementPage() {
		PageFactory.initElements(driver, this);
		excelUtil = new ExcelUtil(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\ocl\\qa\\testdata\\OCLTestData.xlsx");
		initializeSectionXPathMap();
	}

	// Initialize section XPath mapping
	private void initializeSectionXPathMap() {
		sectionXPathMap = new HashMap<>();
		sectionXPathMap.put("Dashboard", "//table/tbody/tr/td[1][contains(text(),'Dashboard')]");
		sectionXPathMap.put("Suppliers", "//table/tbody/tr/td[1][contains(text(),'Suppliers')]");
		sectionXPathMap.put("Clients", "//table/tbody/tr/td[1][contains(text(),'Clients')]");
		sectionXPathMap.put("Invoice", "//table/tbody/tr/td[1][contains(text(),'Invoice')]");
		// Add all other sections...
	}

	public void clickRolesLink() {
		rolesLink.click();
	}

	public void clickAddRoleButton() {
		addRoleButton.click();
	}

	public String getUserManagementPageTitle() {
		return userManagementPageTitle.getText();
	}

	public void creatingNewRole() {
		clickRolesLink();
		OCLUtil.waitingForElementToBeVisible(addRoleButton);
		clickAddRoleButton();
		System.out.println("You are inside the excel file");
		System.out.println("Role name is " + excelUtil.getCellData("roles", "Rolename", 1));
		roleNameInput.sendKeys(excelUtil.getCellData("roles", "Rolename", 2));

		Select serviceSelect = new Select(serviceDropdown);
		serviceSelect.selectByVisibleText(excelUtil.getCellData("roles", "RoleType", 2));

		// Add a wait to ensure the options are loaded
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // Replace with explicit wait if needed

		excelUtil.performActionsBasedOnExcel("roles", driver);
		roleSaveButton.click();

	}

	public void givingThePermissionsToRole(String sheetName, WebDriver driver) {
		try {
			// Get headers from the Excel sheet
			List<String> headers = excelUtil.getHeaders(sheetName);

			for (String header : headers) {
				if (!header.isEmpty() && sectionXPathMap.containsKey(header)) {
					String sectionXPath = sectionXPathMap.get(header);

					// Define actions for permissions
					String[] actions = { "Read", "Write", "Create", "Delete" };
					for (String action : actions) {
						String checkboxXPath = sectionXPath + "/following-sibling::td//input[@name='" + action + "']";
						try {
							WebElement checkbox = driver.findElement(By.xpath(checkboxXPath));
							if (!checkbox.isSelected()) {
								checkbox.click();
								System.out.println("Clicked checkbox for: " + header + " -> " + action);
							}
						} catch (Exception e) {
							System.out.println("Checkbox not found for: " + header + " -> " + action);
						}
					}
				} else {
					System.out.println("Invalid or missing section: " + header);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void selectCheckboxByIndex(WebDriver driver, String sectionXPath, int index) {
		try {
			List<WebElement> checkboxes = driver.findElements(By.xpath(sectionXPath + "//input[@type='checkbox']"));
			if (index < checkboxes.size()) {
				WebElement checkbox = checkboxes.get(index);
				if (!checkbox.isSelected()) {
					checkbox.click();
				}
			} else {
				System.out.println("Index out of range for checkboxes: " + index);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void clickingOnRolesTab() {
		rolesLink.click();
	}
}
