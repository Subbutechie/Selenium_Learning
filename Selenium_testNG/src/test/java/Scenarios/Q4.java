package Scenarios;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


/*Imagine the login form is inside a frame, and you need to automate the login process from within that frame. The frame's id is "loginFrame".

Please write a Selenium test that:

Switches to the frame using its id.
Enters the username and password.
Clicks the login button.
Verifies that the login was successful (for example, a "Welcome" message is displayed).*/
public class Q4 {
	
	static WebDriver driver;
	
	@Test
	void answer() {
		
		driver = new EdgeDriver();
		
		driver.switchTo().frame("loginFrame");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("loginFrame"));
		
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("username");
		
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("password");
		
		WebElement login = driver.findElement(By.id("submit"));
		login.click();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("welcomeMessage")));
		
		WebElement success = driver.findElement(By.id("welcomeMessage"));
		
		assertTrue(success.isDisplayed(),"Welcome message should be dispalyed");
		assertTrue(success.getText().equalsIgnoreCase("Welcome, User!"));
		
		
		
		driver.quit();
		
	}
	
	@Test
    public void Solution() {
        driver = new EdgeDriver();
        
        // Navigate to the page containing the iframe
        driver.get("file:///path/to/your/mainPageWithIframe.html");
        
        // Switch to the iframe
        driver.switchTo().frame("loginFrame");
        
        // Wait for the elements inside the frame to be available
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Locate the username and password fields and enter the data
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("username");
        
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("password");
        
        // Click the login button
        WebElement login = driver.findElement(By.id("submit"));
        login.click();
        
        // Wait until the welcome message is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("welcomeMessage")));
        
        // Verify the welcome message
        WebElement successMessage = driver.findElement(By.id("welcomeMessage"));
        assertTrue(successMessage.isDisplayed(), "The welcome message should be displayed.");
        assertEquals(successMessage.getText(), "Welcome, User!", "The welcome message text is incorrect.");
        
        // Clean up after the test
        driver.quit();
    }

}
