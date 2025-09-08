package com.base;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class BaseClass {
		
	    public static WebDriver driver;

	    public static void initializeDriver(String browser) {
	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	            driver.manage().window().maximize();
	        } else {
	            throw new RuntimeException("Only Chrome is supported in this example.");
	        }
	    }

	    public static void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}


