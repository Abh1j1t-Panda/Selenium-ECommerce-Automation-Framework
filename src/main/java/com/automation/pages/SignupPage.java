package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select; // Import for Dropdowns

public class SignupPage {

    private WebDriver driver;

    // Locators
    private By accountInfoText = By.xpath("//b[contains(text(),'Enter Account Information')]");
    private By genderMale = By.id("id_gender1");
    private By passwordInput = By.id("password");
    private By dayDropdown = By.id("days");
    private By monthDropdown = By.id("months");
    private By yearDropdown = By.id("years");
    private By newsletterCheckbox = By.id("newsletter");
    
    // --- Locators: Address Info (NEW!) ---
    private By firstNameInput = By.id("first_name");
    private By lastNameInput = By.id("last_name");
    private By addressInput = By.id("address1");
    private By countryDropdown = By.id("country");
    private By stateInput = By.id("state");
    private By cityInput = By.id("city");
    private By zipInput = By.id("zipcode");
    private By mobileInput = By.id("mobile_number");
    
    // --- Locator: Continue Button ---
    private By continueBtn = By.linkText("Continue");
    
    // --- Locator: Button ---
    private By createAccountBtn = By.xpath("//button[@data-qa='create-account']");
    private By accountCreatedText = By.xpath("//b[contains(text(),'Account Created')]");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isAccountInfoPageLoaded() {
        return driver.findElement(accountInfoText).isDisplayed();
    }

    public void fillAccountDetails(String password, String day, String month, String year) {
        // 1. Click Radio Button
        driver.findElement(genderMale).click();

        // 2. Type Password
        driver.findElement(passwordInput).sendKeys(password);

        // 3. Handle Dropdowns (The Special Part)
        // We wrap the WebElement inside a 'Select' object to get special methods like selectByVisibleText
        Select selectDay = new Select(driver.findElement(dayDropdown));
        selectDay.selectByVisibleText(day);

        Select selectMonth = new Select(driver.findElement(monthDropdown));
        selectMonth.selectByVisibleText(month);

        Select selectYear = new Select(driver.findElement(yearDropdown));
        selectYear.selectByVisibleText(year);
        
        // 4. Click Checkbox
        driver.findElement(newsletterCheckbox).click();
    }
    
    // NEW METHOD: Fill the Address form
    public void fillAddressDetails(String firstName, String lastName, String address, String state, String city, String zip, String mobile) {
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(addressInput).sendKeys(address);
        
        // Country is a dropdown, so we use Select
        new Select(driver.findElement(countryDropdown)).selectByVisibleText("India");
        
        driver.findElement(stateInput).sendKeys(state);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(zipInput).sendKeys(zip);
        driver.findElement(mobileInput).sendKeys(mobile);
    }
    
    // NEW METHOD: Click the Create Account button
    public void clickCreateAccount() {
        driver.findElement(createAccountBtn).click();
    }
    
    // NEW METHOD: Verify success message
    public boolean isAccountCreated() {
        return driver.findElement(accountCreatedText).isDisplayed();
    }
    
 // --- Action: Click Continue ---
    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }
}