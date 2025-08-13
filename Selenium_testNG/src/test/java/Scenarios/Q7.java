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

/*You are testing a file upload feature on a webpage.
The form contains an input field of type file, where the user can select a file to upload.
Once the file is selected, the user clicks a "Submit" button.
Your Task:
Select a file (you can use a file on your local system, e.g., a text file).
Click the "Upload" button to submit the form.
Verify that the upload is successful,
e.g., by checking if a success message is displayed 
(you can simulate this by checking for a message in the #message element).*/
public class Q7 {
	
	static WebDriver driver;
	
	@Test
	public void answer() {
		driver = new EdgeDriver();
		
		String filename = "abc.txt";
		WebElement file = driver.findElement(By.id("fileInput"));
		file.sendKeys(filename);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElement(file, filename));
		
		WebElement submit = driver.findElement(By.id("submitButton"));
		submit.click();
		
		
		WebElement success = driver.findElement(By.id("message"));
		assertTrue(success.isDisplayed());
		
		
		driver.quit();
	}
	
	 @Test
	    public void Solution() {
	        driver = new EdgeDriver();
	        
	        // Absolute path of the file to be uploaded (adjust to your file location)
	        String filePath = "C:\\path\\to\\your\\file\\abc.txt";
	        
	        // Locate the file input element and upload the file
	        WebElement fileInput = driver.findElement(By.id("fileInput"));
	        fileInput.sendKeys(filePath);
	        
	        // Wait for the file path to be populated in the input field (this can be optional, depending on the UI behavior)
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.textToBePresentInElementValue(fileInput, "abc.txt"));

	        // Locate and click the upload button
	        WebElement submitButton = driver.findElement(By.id("submitButton"));
	        submitButton.click();
	        
	        // Wait for the success message to appear
	        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
	        
	        // Verify the success message is displayed
	        assertTrue(successMessage.isDisplayed(), "Success message should be displayed.");
	        
	        // Clean up
	        driver.quit();
	    }

}
