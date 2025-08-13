package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class frames {
	
	static WebDriver driver;
	
	@BeforeAll
	public static void setUp(){
		driver = WebDriverManager.edgedriver().create();		
	}
	
	
	@AfterAll
	public static void tearDown() {
		
		driver.quit();
	}
	
	
	@Test
	void testIframes() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/iframes.html");
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofMillis(10000));
		
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("my-iframe"));
		
		By pName = By.tagName("p");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(pName, 0));
		
		List<WebElement> paragraphs = driver.findElements(pName);
		assertThat(paragraphs).hasSize(20);
	}
	
	@Test
	void testHandlingFrames() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/frames.html");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		String frameName = "frame-body";
		wait.until(ExpectedConditions.presenceOfElementLocated(By.name(frameName)));
		driver.switchTo().frame(frameName);
		
		By pName = By.tagName("p");
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(pName, 0));
		
		List<WebElement> paragraphs = driver.findElements(pName);
		assertThat(paragraphs).hasSize(20);
		
	}
	
	

}
