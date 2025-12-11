package com.ocl.qa.utils;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;
import com.ocl.qa.base.OCLBase;

public class OCLUtil extends OCLBase {

	public static long IMPLICIT_UNIT_VALUE = 20;
	public static long PAGE_UNIT_VALUE = 20;

	static Faker faker = new Faker();
	static Select select;
	static WebDriverWait wait;
	static Actions actions;

	public String getRandomEmail() {
		String email = faker.internet().emailAddress();
		return email;
	}

	public String getRandomCompanyName() {
		String companyName = faker.company().name();
		return companyName;
	}

	public String getRandomStreetAddress() {
		String streetAddress = faker.address().streetAddress();
		return streetAddress;
	}

	public String getRandomCity() {
		String city = faker.address().city();
		return city;
	}

	public String getRandomVATNumber() {
		String vatNumber = faker.number().digits(10);
		return vatNumber;
	}

	public String getRandomRegistrationNumber() {
		String registrationNumber = faker.number().digits(10);
		return registrationNumber;
	}

	public String getRandomCategoryName() {
		String categoryName = faker.commerce().department();
		return categoryName;
	}

	public String getRandomCategoryCode() {
		String categoryCode = faker.regexify("[A-Z0-9]{10}"); // Generates a 10-character alphanumeric string
		return categoryCode;
	}

	public static void selectDropDownByVisibleText(WebElement text, String value) {
		actions.moveToElement(text).click().build().perform();
		select = new Select(text);
		select.selectByVisibleText(value);
	}

	public static void selectDropDownByValue(WebElement text, String value) {

		select = new Select(text);
		select.selectByValue(value);
	}

	public static void selectDropDownByIndex(WebElement text, int index) {
		select = new Select(text);
		select.selectByIndex(index);
	}

	public void waitingForElementsToBeVisible(List<WebElement> element) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfAllElements(element));
	}

	public static String getRandomTax() {

		String[] taxNames = { "VAT", "GST", "Sales Tax", "Service Tax", "Luxury Tax" };

		Random random = new Random();
		String taxName = taxNames[random.nextInt(taxNames.length)];
		return taxName;

	}

	public static WebElement waitingForElementToBeVisible(WebElement element) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	public static void clickingOnElementUsingActions(WebElement element) {

		actions = new Actions(driver);
		actions.moveToElement(element).click().build().perform();
	}

	public static String gettingRandomTaxRate() {

		String num = faker.number().digits(2);
		return num;
	}

	public static String gettingRandomDate() {
		String randomDate = new SimpleDateFormat("yyyy-MM-dd")
				.format(faker.date().past(365, java.util.concurrent.TimeUnit.DAYS));
		System.out.println("Random Date: " + randomDate);

		return randomDate;
	}

	public static void clickingEnterButtonInKeyboard() throws AWTException {
		robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

	}

	public void clickingOnDropDownUsingActions(WebElement element) {
		Actions actions = new Actions(driver);
		actions.moveToElement(element).click().build().perform();
		try {
			Thread.sleep(2000); // Adding a delay to ensure the dropdown is fully opened
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void pressingTabButton() {

		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
	}

	public static void pressingEnterButton() {

		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void pressingDownArrowButton() {

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
	}

	public static String generatingRandomCode() {
		String randomCode = "";

		randomCode = faker.regexify("[A-Z]{3}"); // Generates a 10-character alphanumeric string

		return randomCode;
	}

	public static int gettingRandomNumber() {
		return faker.number().numberBetween(1, 5);
	}

	public static String gettingRandomName() {
		
		return faker.name().nameWithMiddle();
	}

	public Robot getRobotInstance() {
		// TODO Auto-generated method stub
		return null;
	}
}
