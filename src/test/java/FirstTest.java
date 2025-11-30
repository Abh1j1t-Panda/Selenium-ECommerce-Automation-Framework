import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstTest {

    @Test
    public void testLoginFlow() {
        // 1. Launch Browser (Selenium Manager handles the chromedriver.exe automatically!)
        WebDriver driver = new ChromeDriver();
        
        // 2. Maximize the window and add a wait mechanism
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 3. Navigate to the URL
        driver.get("https://automationexercise.com/");

        // 4. Verify we are on the correct page (Basic Assertion)
        String actualTitle = driver.getTitle();
        System.out.println("Page Title is: " + actualTitle);
        
        // Simple assertion to make sure we are on the Automation Exercise site
        Assert.assertTrue(actualTitle.contains("Automation Exercise"), "Title does not match!");

        // 5. Find the 'Signup / Login' button and click it
        // We are using the "Link Text" locator here because it is visible text
        WebElement loginLink = driver.findElement(By.linkText("Signup / Login"));
        loginLink.click();

        // 6. Verify we reached the Login page
        WebElement loginHeader = driver.findElement(By.xpath("//h2[contains(text(),'Login to your account')]"));
        Assert.assertTrue(loginHeader.isDisplayed(), "Login Header not visible!");

        System.out.println("Test Passed: Login Page loaded successfully!");

        // 7. Close the browser
        driver.quit();
    }
}