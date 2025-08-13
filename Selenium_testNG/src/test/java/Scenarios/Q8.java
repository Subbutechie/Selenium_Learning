package Scenarios;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

/*Now, let’s test a scenario where an element is removed from the DOM and re-added,
leading to a StaleElementReferenceException.

Imagine a list of items where each item has a "Delete" button. When the delete button is clicked, the item is removed from the list,
and the page updates dynamically.

Your task is to:

Click the "Delete" button of the first item.
Ensure the item is removed from the list.
Verify the updated list to ensure that the item was deleted.*/


/*When you're working with dynamic elements, like deleting an item from a list, you might encounter a StaleElementReferenceException. 
This happens when you reference an element that no longer exists or has been updated in the DOM (Document Object Model) after the page changes.
This is common when elements are removed or replaced after an action like clicking a delete button.*/
public class Q8 {
	
	static WebDriver driver;
	
	@Test
	private void answer() {
		
		driver = new EdgeDriver();
		
		// Locate the first "Delete" button and click it to delete the first item
		WebElement deleteButton = driver.findElement(By.xpath("//li[@id='item1']//button[contains(text(),'Delete')]"));
		deleteButton.click();
		
		// Wait for the item to be removed from the list (the item is dynamically removed)
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("item1")));
		
		
		// After the item is removed, re-fetch the list to avoid StaleElementReferenceException
		try{
			WebElement Item = driver.findElement(By.id("item1"));
			assertNull(Item,"The item should no longer be in the list");
		}
		catch(NoSuchElementException e) {
			System.out.println("Element deleted successfully!");
		}
		
		 // Verify that there are now only 2 items left in the list
		WebElement itemlist = driver.findElement(By.id("itemList"));
		int numOfItems = itemlist.findElements(By.tagName("li")).size();
		assertEquals(numOfItems,2,"There should be only two items in the list");
		
		driver.quit();
	}
	
}
