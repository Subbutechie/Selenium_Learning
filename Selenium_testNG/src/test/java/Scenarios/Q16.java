package Scenarios;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Q16 {
	
	static WebDriver driver;
	
	@Test
	void myanswer() {
		
		driver = new EdgeDriver();
		
		WebElement table =  driver.findElement(By.id("itemsTable"));
		
		List<WebElement> rows  =  table.findElements(By.xpath("//table[@id='itemsTable']/tbody/tr"));
		
		boolean rowfound = false;
		if(rows.size()>=1) {
			rowfound = true;
		}
		Assert.assertTrue(rowfound,"if there is atleast one row in the table");
		
		
		
		
		for(WebElement row : rows) {
			List<WebElement> columns = row.findElements(By.tagName("td"));
			
			String product = columns.get(0).getText();
			Assert.assertEquals(product, "Product A");
			
			
		}
		
		
		for(WebElement row:rows) {
			List<WebElement> columns = row.findElements(By.tagName("td"));
			
			int  price = Integer.parseInt(columns.get(1).getText().replace("$", ""));
			int quantity = Integer.parseInt(columns.get(2).getText());
			int actualTotal = Integer.parseInt(columns.get(3).getText().replace("$", ""));
			
			
			
			int Expectedtotal = price * quantity;
			Assert.assertEquals(actualTotal, Expectedtotal);
			
		}
		
		driver.quit();
			
	}
	
	public void myAnswer() {
        driver = new EdgeDriver();
        driver.get("your-website-url");  // Replace with your actual URL

        // Find the table by its ID
        WebElement table = driver.findElement(By.id("itemsTable"));
        
        // Find all the rows inside the table
        List<WebElement> rows = table.findElements(By.xpath("//table[@id='itemsTable']/tbody/tr"));
        
        // 1. Verify that the table has at least one row of data
        Assert.assertTrue(rows.size() > 0, "Table should have at least one row of data.");

        // 2. Verify that the price of "Product A" is correct
        boolean productFound = false;
        for (WebElement row : rows) {
            List<WebElement> columns = row.findElements(By.tagName("td"));
            
            String product = columns.get(0).getText();
            if (product.equals("Product A")) {
                productFound = true;
                int price = Integer.parseInt(columns.get(1).getText().replace("$", ""));
                Assert.assertEquals(price, 10, "Price for Product A should be $10.");
                break;
            }
        }
        Assert.assertTrue(productFound, "Product A should be in the table.");
        
        // 3. Verify that the total price is correct for each item (price * quantity)
        for (WebElement row : rows) {
            List<WebElement> columns = row.findElements(By.tagName("td"));
            
            String product = columns.get(0).getText();
            int price = Integer.parseInt(columns.get(1).getText().replace("$", ""));
            int quantity = Integer.parseInt(columns.get(2).getText());
            int actualTotal = Integer.parseInt(columns.get(3).getText().replace("$", ""));
            
            // Calculate expected total
            int expectedTotal = price * quantity;
            
            // Assert that the actual total matches the expected total
            Assert.assertEquals(actualTotal, expectedTotal, "Total price for " + product + " is incorrect.");
        }
        
        driver.quit();
    }

}
