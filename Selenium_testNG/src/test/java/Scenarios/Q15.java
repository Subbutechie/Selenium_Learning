package Scenarios;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*Scenario:
You are testing a form with a date input field. The date format is MM/DD/YYYY, and the user must select a valid date. If the date entered is invalid, an error message should be displayed.

How would you write a Selenium test using TestNG to:

Enter a valid date into the field and verify that the error message does not appear.
Enter an invalid date (e.g., 32/13/2025) and verify that the error message appears.*/
public class Q15 {
	
	WebDriver driver;

    @BeforeMethod
    public void setup() {
        // Set up WebDriver
        driver = new ChromeDriver();
        driver.get("your-website-url");  // Replace with your actual URL
    }

    @Test
    public void testValidDate() {
        // Locate the date input field
        WebElement dateInput = driver.findElement(By.id("dateInput"));
        
        // Enter a valid date
        dateInput.sendKeys("12/25/2025");

        // Wait for the error message to be hidden (since it's not supposed to show for valid date)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("errorMessage")));

        // Assert that the error message is not visible
        WebElement errorMessage = driver.findElement(By.id("errorMessage"));
        Assert.assertFalse(errorMessage.isDisplayed(), "Error message should not be displayed for a valid date.");
    }

    @Test
    public void testInvalidDate() {
        // Locate the date input field
        WebElement dateInput = driver.findElement(By.id("dateInput"));
        
        // Enter an invalid date
        dateInput.sendKeys("32/13/2025");

        // Wait for the error message to be visible (since it's supposed to show for an invalid date)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("errorMessage")));

        // Assert that the error message is displayed
        WebElement errorMessage = driver.findElement(By.id("errorMessage"));
        Assert.assertTrue(errorMessage.isDisplayed(), "Error message should be displayed for an invalid date.");
    }


}
