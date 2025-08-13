package Scenarios;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/*Now, let's test a scenario with JavaScript pop-up alerts.
Imagine you are automating a test where, upon clicking a "Delete" button for an item
in a list, an alert pop-up appears with the message 
"Are you sure you want to delete this item?". You need to handle this alert.

How would you approach handling this pop-up alert in Selenium?

Let me know how you'd handle this!
*/
public class Q9 {

	static WebDriver driver;

	@Test
	private void answer() {
		driver = new EdgeDriver();

		// Wait until the alert is present
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());

		Alert confirmAlert = driver.switchTo().alert();

		assertEquals(confirmAlert.getText(), "Are you sure you want to delete this item?");

		confirmAlert.accept();

	}

	@Test
	public void solution() {
		driver = new EdgeDriver();

		// Navigate to the page with the "Delete" button and trigger the alert
		driver.get("file:///path/to/your/pageWithDeleteAlert.html");

		// Locate the "Delete" button and click it to trigger the alert
		WebElement deleteButton = driver.findElement(By.id("deleteButton"));
		deleteButton.click();

		// Wait until the alert is present
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());

		// Switch to the alert
		Alert confirmAlert = driver.switchTo().alert();

		// Assert the alert's text
		assertEquals(confirmAlert.getText(), "Are you sure you want to delete this item?");

		// Accept the alert (click "OK")
		confirmAlert.accept();

		// Optionally, verify that the item was deleted (e.g., the item is no longer
		// visible)
		WebElement deletedItem = null;
		try {
			deletedItem = driver.findElement(By.id("itemToDelete"));
		} catch (NoSuchElementException e) {
			System.out.println("Item deleted successfully.");
		}

		assertNull(deletedItem, "Item should be deleted and no longer present on the page.");

		// Clean up after the test
		driver.quit();

	}

}
