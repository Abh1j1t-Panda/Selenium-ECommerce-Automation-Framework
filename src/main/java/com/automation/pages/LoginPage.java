package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Locator for the "Login to your account" text
    private By loginHeader = By.xpath("//h2[contains(text(),'Login to your account')]");

    private By signupNameInput = By.name("name");
    private By signupEmailInput = By.xpath("//input[@data-qa='signup-email']");
    private By signupBtn = By.xpath("//button[@data-qa='signup-button']");
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Action: Check if the header is visible
    public boolean isLoginHeaderDisplayed() {
        return driver.findElement(loginHeader).isDisplayed();
    }
    
    // New Method: This combines three actions into one "Business Function"
    public void signup(String name, String email) {
        driver.findElement(signupNameInput).sendKeys(name);
        driver.findElement(signupEmailInput).sendKeys(email);
        driver.findElement(signupBtn).click();
    }
}