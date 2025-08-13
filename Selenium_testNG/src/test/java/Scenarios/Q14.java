package Scenarios;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;


/*You need to test a form that has a multi-step process (e.g., an "Add to Cart" process followed by a "Checkout" process). 
 * After completing the steps, the form shows a confirmation message with an order summary.

How would you write a Selenium test using TestNG to:

Add an item to the cart.
Proceed to the checkout.
Verify that the order summary contains the correct details (e.g., item name, quantity, price).
Ensure that a confirmation message appears after checkout.*/
public class Q14 {
	
	static WebDriver driver;
	
	@Test
	void myanswer() {
		//Assuming the product page is open
		WebElement prod =  driver.findElement(By.className("product"));
		
		Actions action = new Actions(driver);
		action.moveToElement(prod).build().perform();;
		
		WebElement add = driver.findElement(By.id("addToCart"));
		add.click();		
		
		//Assuming the cart is a link with an icon
		WebElement cart = driver.findElement(By.id("cartSection"));
		cart.click();
		
		WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product")));
		
		
		driver.findElement(By.id("proceedToCheckout")).click();
		
		
		WebElement name =  driver.findElement(By.id("itemName"));
		Assert.assertEquals(name.getText(), "A");
		
		
		WebElement price =  driver.findElement(By.id("itemPrice"));
		assertEquals(price.getText(), "$50");
		
		driver.findElement(By.id("confirmOrder")).click();
		
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmationMessage")));
		String message = driver.findElement(By.id("confirmationMessage")).getText();
		assertEquals(message, "Order Confirmed! Thank you for your purchase.");
		
		driver.quit();
		
	}
	
	 public void Solution() {
	       
	        driver.get("your-website-url");

	        // Assuming the product page is open and locating the product
	        WebElement product = driver.findElement(By.className("product"));
	        Actions action = new Actions(driver);
	        action.moveToElement(product).perform();

	        // Adding the product to the cart
	        WebElement addToCartButton = driver.findElement(By.id("addToCart"));
	        addToCartButton.click();

	        // Wait for cart to be displayed
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cartSection")));

	        // Proceed to checkout
	        WebElement proceedToCheckoutButton = driver.findElement(By.id("proceedToCheckout"));
	        proceedToCheckoutButton.click();

	        // Wait for the order summary section
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("itemName")));

	        // Verifying the order details
	        WebElement itemName = driver.findElement(By.id("itemName"));
	        Assert.assertEquals(itemName.getText(), "Product A", "Item name does not match");

	        WebElement itemPrice = driver.findElement(By.id("itemPrice"));
	        Assert.assertEquals(itemPrice.getText(), "$50", "Item price does not match");

	        // Confirm the order
	        WebElement confirmOrderButton = driver.findElement(By.id("confirmOrder"));
	        confirmOrderButton.click();

	        // Wait for confirmation message
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmationMessage")));
	        WebElement confirmationMessage = driver.findElement(By.id("confirmationMessage"));
	        Assert.assertEquals(confirmationMessage.getText(), "Order Confirmed! Thank you for your purchase.", "Confirmation message is incorrect");

	        // Close the browser
	        driver.quit();
	    }

}
