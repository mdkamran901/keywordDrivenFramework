package com.pages;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class GmailLoginPage {
	    private WebDriver driver;

	    private By signInLink = By.xpath("//body/div[@id='root']/div/header/div/div/a[2]");
	    private By emailInput = By.xpath("//input[@id='identifierId']");
	    private By emailNext = By.xpath("//span[normalize-space()='Next']");
	    private By passwordInput = By.name("Passwd");
	    private By passwordNext = By.id("passwordNext");

	    public GmailLoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void clickSignInLink() {
	        driver.findElement(signInLink).click();
	    }

	    public void enterEmail(String email) {
	        driver.findElement(emailInput).sendKeys(email);
	    }

	    public void clickEmailNext() {
	        driver.findElement(emailNext).click();
	    }

	    public void enterPassword(String password) {
	        driver.findElement(passwordInput).sendKeys(password);
	    }

	    public void clickPasswordNext() {
	        driver.findElement(passwordNext).click();
	    }
	}


