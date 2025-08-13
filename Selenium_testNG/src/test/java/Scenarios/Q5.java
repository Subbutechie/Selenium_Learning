package Scenarios;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/*Now, let's move on to handling alert pop-ups. Imagine that after submitting the login form, an alert is triggered saying "Login successful!"

Can you write a test case that:

Submits the login form.
Waits for the alert to appear.
Accepts the alert.
Verifies that the alert's message is correct.
*/
public class Q5 {
	
	static WebDriver driver;
	
	@Test
	public void answer() {
	
		driver =  new EdgeDriver();
		
		driver.findElement(By.tagName("button")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert = driver.switchTo().alert();
		assertEquals(alert.getText(),"Login successful!","alert meassage is nor correct");
		alert.accept();
		
		
		driver.quit();

	}
	
	 @Test
	    public void testAlert() {
	        driver = new EdgeDriver();

	        // Navigate to the page containing the login form
	        driver.get("file:///path/to/your/loginPageWithAlert.html");

	        // Locate the login button and click it (adjusting the locator to correct element)
	        WebElement loginButton = driver.findElement(By.tagName("button")); // Updated selector
	        loginButton.click();

	        // Wait for the alert to appear
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.alertIsPresent());

	        // Switch to the alert and verify its message
	        Alert alert = driver.switchTo().alert();
	        assertEquals(alert.getText(), "Login successful!", "Alert message is not correct");

	        // Accept the alert
	        alert.accept();

	        // Clean up after the test
	        driver.quit();
	    }

}
