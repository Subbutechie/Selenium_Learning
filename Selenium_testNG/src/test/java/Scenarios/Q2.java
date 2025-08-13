package Scenarios;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/*
 * The login page also has a "Forgot Password?" link that opens a modal with a
 * "Reset Password" form. The modal contains a text field for the user's email
 * address and a submit button. How would you write a Selenium test to verify
 * the modal opens correctly when the "Forgot Password?" link is clicked and
 * that the email input field is present?
 */
public class Q2 {
	
	static WebDriver driver;
	
	
	
	@Test
	void test() {
		
		driver = new EdgeDriver();
		
		driver.findElement(By.linkText("Forgot Password?")).click();
		
		WebElement modal =driver.findElement(By.id("forgotPasswordModal"));
		
		WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(modal));
		
		driver.findElement(By.id("email")).isDisplayed();
		
		driver.quit();
	}
	
	@Test
	void answer() {
		
		 // Navigate to the login page (use actual URL or local file path)
        driver.get("file:///path/to/your/loginPage.html");

        // Click the 'Forgot Password?' link
        driver.findElement(By.linkText("Forgot Password?")).click();

        // Wait until the modal is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("forgotPasswordModal")));
        
        // Assert that the modal is displayed
        assertTrue(modal.isDisplayed(), "The 'Forgot Password' modal is not displayed.");

        // Check if the email input field is displayed
        WebElement emailField = driver.findElement(By.id("email"));
        assertTrue(emailField.isDisplayed(), "The email input field is not displayed in the modal.");

        // Clean up after the test
        driver.quit();
    
	}
	
	
	
}
