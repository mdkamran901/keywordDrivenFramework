package com.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.base.BaseClass;
import com.pages.GmailLoginPage;

public class GmailActionKeywords extends BaseClass {
	
	public static GmailLoginPage loginPage;

	public static void openBrowser(String browser) {
		initializeDriver(browser);
		loginPage = new GmailLoginPage(driver);
	}

	public static void navigate(String url) {
		driver.get(url);
	}

	public static void clickSignIn() {
		loginPage.clickSignInLink();
	}

	public static void enterEmail(String email) {
		loginPage.enterEmail(email);
	}

	public static void clickEmailNext() {
		loginPage.clickEmailNext();
	}

	public static void enterPassword(String password) {
		loginPage.enterPassword(password);
	}

	public static void clickPasswordNext() {
		loginPage.clickPasswordNext();
	}

	public static void closeBrowser() {
		quitDriver();
	}

	public static WebElement findElement(String locatorType, String locatorValue) {
		switch (locatorType.toLowerCase()) {
		case "id":
			return driver.findElement(By.id(locatorValue));
		case "name":
			return driver.findElement(By.name(locatorValue));
		case "xpath":
			return driver.findElement(By.xpath(locatorValue));
		case "css":
			return driver.findElement(By.cssSelector(locatorValue));
		default:
			throw new IllegalArgumentException("Unsupported locator type: " + locatorType);
		}
	}

	

}
