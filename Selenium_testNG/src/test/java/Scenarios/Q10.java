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

/*Let’s move on to working with frames and iframes.

You’re testing a webpage that contains an iframe. 
The iframe contains a form with an input field and a submit button. 
Your task is to:

Switch to the iframe.
Fill out the form inside the iframe.
Submit the form.
Switch back to the main page and verify that the form was successfully submitted (e.g., a success message appears).*/
public class Q10 {
	
	static WebDriver driver;
	
	@Test
	private void answer() {
		driver = new EdgeDriver();
		
		driver.get("pathtothepage");
		
		driver.switchTo().frame("myFrame");
		
		WebElement field = driver.findElement(By.id("username"));
		field.sendKeys("name");
		
		WebElement submit = driver.findElement(By.tagName("button"));
		submit.click();
		
		driver.switchTo().defaultContent();
		
		WebElement success = driver.findElement(By.id("successmessage"));
		assertTrue(success.isDisplayed(),"The form is submitted successfully");
		
		driver.quit();
		
	}
	
	 @Test
	    public void Solution() {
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

}
