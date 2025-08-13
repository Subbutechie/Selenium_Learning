package Scenarios;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/*Now let's move to handling dynamic tables.

Imagine you need to verify that a table on a webpage contains specific values. The table looks like this:
	<table id="userTable">
<thead>
  <tr>
    <th>User</th>
    <th>Email</th>
    <th>Status</th>
  </tr>
</thead>
<tbody>
  <tr>
    <td>Jane Smith</td>
    <td>janesmith@example.com</td>
    <td>Inactive</td>
  </tr>
</tbody>
</table>
Your task is to verify that the user "Jane Smith" has the status "Inactive".
How would you approach this using Selenium?*/
public class Q6 {
	
	
	static WebDriver driver;
	
	@Test
	public void solution() {
		driver.get("pagewiththe table");
		
		// Wait for the table to load (in case it's dynamically loaded)
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id("userTable")));
		
		// Locate the table
		WebElement datatable = driver.findElement(By.id("userTable"));
		
		// Get all the rows in the table body (tbody)
		List<WebElement> rows = datatable.findElements(By.xpath("//table[@id = 'userTable']/tbody/tr"));
		
		
		// Iterate through each row and check for "Jane Smith" in the first column (username)
		boolean elementFound = false;
		for(WebElement row : rows) {
			List<WebElement> columns = row.findElements(By.tagName("td"));
			
			 // Check if the first column contains "Jane Smith"
			if(columns.get(0).equals("Jane Smith")) {
				
				// Check if the status in the third column is "Inactive"
				String status = columns.get(2).getText();
				assertEquals(status, "Inactive", "The status for Jane Smith is not correct");
				elementFound = true;
				break;
			}
		}
		
		// If no row with "Jane Smith" is found, fail the test
		assertTrue(elementFound,"Jane Smith is not found in the table");
		
		
		driver.quit();
		
	}

}
