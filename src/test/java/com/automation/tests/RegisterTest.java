package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.pages.SignupPage;

public class RegisterTest extends BaseTest {

    @Test
    public void verifyUserCanRegisterAndDeleteAccount() {
        // Initialize Pages
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignupPage signupPage = new SignupPage(driver);

        // --- 1. Navigate & Signup ---
        homePage.clickSignupLogin();
        
        String uniqueEmail = "automation" + System.currentTimeMillis() + "@test.com";
        loginPage.signup("Automation King", uniqueEmail);

        // --- 2. Fill Account Details ---
        Assert.assertTrue(signupPage.isAccountInfoPageLoaded(), "Account Info page not loaded!");
        signupPage.fillAccountDetails("Password123", "12", "January", "2000");
        signupPage.fillAddressDetails("John", "Doe", "123 Street Name", "Maharashtra", "Mumbai", "400001", "9988776655");

        // --- 3. Create Account ---
        signupPage.clickCreateAccount();
        Assert.assertTrue(signupPage.isAccountCreated(), "Account was NOT created successfully!");

        // --- 4. Continue & Verify Login ---
        signupPage.clickContinue();
        Assert.assertTrue(homePage.isUserLoggedIn(), "User is NOT logged in!");
        
        // --- 5. Delete Account (Cleanup) ---
        homePage.clickDeleteAccount();
        Assert.assertTrue(homePage.isAccountDeleted(), "Account was NOT deleted!");

        System.out.println("Test Passed: Cycle complete (Register -> Login -> Delete)");
    }
}