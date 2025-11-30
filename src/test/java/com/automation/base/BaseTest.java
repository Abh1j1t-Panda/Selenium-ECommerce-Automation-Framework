package com.automation.base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    // We make this 'protected' so our Test classes can see it
    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        // This runs automatically BEFORE every single test
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // Navigate to the site
        driver.get("https://automationexercise.com/");
    }

    //@AfterMethod
//    public void tearDown() {
//        // This runs automatically AFTER every single test
//        if (driver != null) {
//            driver.quit();
//        }
//    }
}