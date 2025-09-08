package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.BaseClass;

public class GoogleHomePage extends BaseClass {

	public static WebElement getSearchBox() {
		return driver.findElement(By.name("q"));
	}

	public static WebElement getSearchButton() {
		return driver.findElement(By.name("btnK"));
	}

	public static void enterSearchText(String text) {
		getSearchBox().sendKeys(text);
	}

	public static void clickSearchButton() {
		getSearchButton().click();
	}
}
