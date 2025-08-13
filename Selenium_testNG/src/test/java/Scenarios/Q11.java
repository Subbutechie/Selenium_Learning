package Scenarios;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;




public class Q11 {

    static WebDriver driver;

    @Test
    public void testFormSubmissionInIframe() {
        driver = new EdgeDriver();
        
        // Navigate to the page with the iframe
        driver.get("file:///path/to/your/pageWithIframe.html");
        
        // Switch to the iframe to interact with elements inside it
        driver.switchTo().frame("myFrame");
        
        // Fill the form inside the iframe
        WebElement field = driver.findElement(By.id("username"));
        field.sendKeys("name");
        
        WebElement submitButton = driver.findElement(By.tagName("button"));
        submitButton.click();
        
        // Switch back to the main page (default content)
        driver.switchTo().defaultContent();
        
        // Wait for the success message to appear (use explicit wait)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("successmessage")));
        
        // Assert the success message is displayed
        assertTrue(successMessage.isDisplayed(), "The form should be submitted successfully.");
        
        // Clean up after the test
        driver.quit();
    }


/*
 * Question 11: Handling Dropdowns with Dynamic Options Let’s move on to another
 * scenario: handling dropdowns with dynamic options.
 * 
 * You are testing a form that contains a dropdown, and the options in the
 * dropdown change based on the selection made in another dropdown (cascading
 * dropdowns). After selecting a value from the first dropdown, the second
 * dropdown options update. Your task is to:
 * 
 * Select a value from the first dropdown. Wait for the second dropdown to
 * update with new options. Select a value from the second dropdown. Submit the
 * form.
 */

	@Test
    public void testCascadingDropdowns() {
        driver = new EdgeDriver();
        
        // Navigate to the HTML page with cascading dropdowns
        driver.get("file:///path/to/your/cascadingDropdowns.html");
        
        // Select a country from the first dropdown (Country dropdown)
        WebElement countryDropdown = driver.findElement(By.id("country"));
        Select countrySelect = new Select(countryDropdown);
        countrySelect.selectByVisibleText("USA");
        
        // Wait for the city dropdown to be populated based on the country selection
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("city")));
        
        // Select a city from the second dropdown (City dropdown)
        WebElement cityDropdown = driver.findElement(By.id("city"));
        Select citySelect = new Select(cityDropdown);
        citySelect.selectByVisibleText("New York");
        
        // Optionally, you can assert that the city selection was successful
        String selectedCity = citySelect.getFirstSelectedOption().getText();
        assertEquals(selectedCity, "New York", "City selection failed!");

        // Submit the form
        WebElement submitButton = driver.findElement(By.tagName("button"));
        submitButton.click();
        
        // After form submission, you can add more assertions based on the success page or confirmation message

        // Clean up after the test
        driver.quit();
    }
}
