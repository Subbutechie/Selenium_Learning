package Scenarios;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;



/*You are testing a login form on a website. The form has two fields: "Username" and "Password", along with a "Login" button. 
 * Sometimes the login button is enabled, and other times it is disabled,
 *  depending on whether both fields are filled in correctly.

You need to write a Selenium test using TestNG to verify that the "Login" button 
is only enabled when both the "Username" and "Password" fields are populated correctly.*/
public class Q13 {
	
	static WebDriver driver;
	
	@Test
	void answer() {
		driver = new EdgeDriver();
		
		//before
		WebElement button =  driver.findElement(By.id("loginBtn"));
		assertTrue(button.isEnabled());
		
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("SubbaReddy");
		
		WebElement pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("ssdfaf");
		
		//after
		assertTrue(button.isEnabled());
		
		driver.quit();
	}
	
	public void testLoginButtonState() {
        // Find the login button and ensure it's disabled initially
        WebElement loginButton = driver.findElement(By.id("loginBtn"));
        Assert.assertFalse(loginButton.isEnabled(), "Login button should be disabled initially");

        // Find the username and password fields and enter data
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.sendKeys("SubbaReddy");

        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("ssdfaf");

        // After filling in both fields, check if the login button is enabled
        Assert.assertTrue(loginButton.isEnabled(), "Login button should be enabled after entering username and password");

        // Optional: Verify the login button is not enabled when either field is empty
        // Clearing the fields and checking the button state again
        usernameField.clear();
        passwordField.clear();
        Assert.assertFalse(loginButton.isEnabled(), "Login button should be disabled when fields are empty");
    }

}
