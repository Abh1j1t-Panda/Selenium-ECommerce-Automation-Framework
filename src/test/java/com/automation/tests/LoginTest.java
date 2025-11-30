package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;

// We 'extend' BaseTest so we automatically get the browser setup/teardown
public class LoginTest extends BaseTest {

    @Test
    public void verifyUserCanNavigateToLoginPage() {
        // 1. Create the Page Objects
        // We pass the 'driver' from BaseTest to the Pages
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // 2. Perform Actions (Read carefully: this reads like English!)
        homePage.clickSignupLogin();

        // 3. Assertions
        boolean isHeaderVisible = loginPage.isLoginHeaderDisplayed();
        Assert.assertTrue(isHeaderVisible, "Login Header was not displayed!");
        
        System.out.println("Test Passed: Framework is working!");
    }
}