package Scenarios;

import static org.assertj.core.api.Assertions.assertThat;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/*
 * The login page has a dropdown where users can select their country before
 * entering their username and password. You need to automate the following:
 * 
 * Ensure that the dropdown loads correctly with a default selected country.
 * Select a country from the dropdown (e.g., "United States"). After selecting
 * the country, verify that the country is correctly selected.
 */
public class Q3{
	
	static WebDriver driver;
	
	@Test
	void answer() {
		
		driver  = new EdgeDriver();
		
		WebElement dropdown = driver.findElement(By.id("country"));
		Select select = new Select(dropdown);
		
		assertNotNull(select.getFirstSelectedOption());
		
		
		select.selectByVisibleText("United States");
		assertThat(select.getFirstSelectedOption().getText()).isEqualTo("United States");
		
		
		driver.quit();
		
	}
	
	
	 public void Solution() {
	        driver = new EdgeDriver();
	        
	        // Navigate to the login page (use actual URL or local file path)
	        driver.get("file:///path/to/your/loginPage.html");
	        
	        // Wait for the dropdown to be visible
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("country")));
	        
	        // Create Select object to interact with the dropdown
	        Select select = new Select(dropdown);

	        // Verify the default selected option
	        String defaultSelectedOption = select.getFirstSelectedOption().getText();
	        assertEquals(defaultSelectedOption, "India", "Default country should be India.");
	        
	        // Select 'United States' from the dropdown
	        select.selectByVisibleText("United States");
	        
	        // Verify that the country is selected correctly
	        String selectedOption = select.getFirstSelectedOption().getText();
	        assertEquals(selectedOption, "United States", "Selected country should be United States.");
	        
	        // Clean up after the test
	        driver.quit();
	    }
	
	
}