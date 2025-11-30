package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    
    private WebDriver driver;

    // --- Locators ---
    private By signupLoginLink = By.linkText("Signup / Login");
    private By loggedInAsText = By.xpath("//*[contains(text(), 'Logged in as')]");
    private By deleteAccountLink = By.linkText("Delete Account");
    private By accountDeletedText = By.xpath("//b[contains(text(),'Account Deleted')]");

    // --- Constructor ---
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Actions ---
    public void clickSignupLogin() {
        driver.findElement(signupLoginLink).click();
    }
    
    // Check if "Logged in as..." is visible
    public boolean isUserLoggedIn() {
        return driver.findElement(loggedInAsText).isDisplayed();
    }
    
    // Click Delete Account
    public void clickDeleteAccount() {
        driver.findElement(deleteAccountLink).click();
    }
    
    // Verify "Account Deleted" message
    public boolean isAccountDeleted() {
        return driver.findElement(accountDeletedText).isDisplayed();
    }
}