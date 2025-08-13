package Scenarios;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Q12 {
	
	
	static WebDriver driver;
	
	@Test
	void answer() {
		
		driver = new EdgeDriver();
		
		WebElement dropdown =  driver.findElement(By.id("myDropdown"));
		dropdown.sendKeys("Man");
		
		WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElement(dropdown, "Mango"));
		
		
		
		
		Select select = new Select(dropdown);
		

		select.selectByVisibleText("Mango");
		
		
		driver.quit();
		
	}
	
	private void solution() {
        WebDriver driver = new EdgeDriver();
        driver.get("your-website-url");

        // Find the dropdown element (we assume it's a regular select dropdown here)
        WebElement dropdown = driver.findElement(By.id("myDropdown"));
        
        // Use Select class to interact with the dropdown
        Select select = new Select(dropdown);
        
        // Search for the option and select it
        select.selectByVisibleText("Mango");

        // Explicit wait to ensure the option was selected
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.textToBePresentInElement(dropdown, "Mango"));

        // Verify that the correct option was selected
        WebElement selectedOption = select.getFirstSelectedOption();
        Assert.assertEquals(selectedOption.getText(), "Mango");

        // Quit the driver
        driver.quit();
    }

}
