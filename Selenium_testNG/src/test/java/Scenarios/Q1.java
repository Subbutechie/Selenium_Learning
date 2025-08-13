package Scenarios;

import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


/*You are automating a web application that requires a login functionality. 
 * The login page contains two fields: username and password.
 *  There is also a "Remember Me" checkbox and a "Login" button. 
 *  Write a test case that verifies if the login works successfully with valid credentials.
 *   Additionally, ensure that the "Remember Me" checkbox is selected by default when the page loads.
*/
public class Q1 {
	
	static WebDriver driver;
	
	@Test
	void test1() {
		driver = WebDriverManager.edgedriver().create();
		
		driver.get("https://www.selenium.dev/documentation/");
		
		byte[] ssdata = ((FirefoxDriver)driver).getFullPageScreenshotAs(OutputType.BYTES);
		System.out.println(ssdata);
//		driver.get("login_page");
//		driver.findElement(By.name("username")).sendKeys("username");
//		driver.findElement(By.name("password")).sendKeys("password");
//		
//		WebElement checkbox = driver.findElement(By.cssSelector("#checkbox"));
//		assertTrue(checkbox.isSelected(), "Remeber me checkbox should be selected by default");
//		
//		//click on login button
//		driver.findElement(By.id("loginButton")).click();
//		
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		WebElement success = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sucessmessage")));
//		
//		//Assert login is successful
//		assertNotNull(success, "Login was not sucessfull");
		
	}
	
	
}
