package com.utils;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
    import com.base.BaseClass;

	public class ActionKeywords extends BaseClass {

	    public static void openBrowser(String browser) {
	        initializeDriver(browser);
	    }

	    public static void navigate(String url) {
	        driver.get(url);
	    }

	    public static void enterText(String locatorType, String locatorValue, String testData) {
	        WebElement element = findElement(locatorType, locatorValue);
	        element.clear();
	        element.sendKeys(testData);
	    }

	    public static void click(String locatorType, String locatorValue) {
	        WebElement element = findElement(locatorType, locatorValue);
	        element.click();
	    }

	    public static void closeBrowser() {
	        quitDriver();
	    }

	    public static WebElement findElement(String locatorType, String locatorValue) {
	        switch (locatorType.toLowerCase()) {
	            case "id": return driver.findElement(By.id(locatorValue));
	            case "name": return driver.findElement(By.name(locatorValue));
	            case "xpath": return driver.findElement(By.xpath(locatorValue));
	            case "css": return driver.findElement(By.cssSelector(locatorValue));
	            default:
	                throw new IllegalArgumentException("Unsupported locator type: " + locatorType);
	        }
	    }

		
	}

