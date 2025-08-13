package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.ParameterizedType;
import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.DriverManagerType;

public class WaitingStrategies {
	
	static WebDriver driver;
	
	@BeforeAll
	public static void setup() {
		driver = WebDriverManager.getInstance(DriverManagerType.EDGE).create();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
	}
	
	@AfterAll
	public static void tearDown() {
		driver.quit();
	}
	
	@Test
	void implicitWait() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/loading-images.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement landscape = driver.findElement(By.id("landscape"));
		assertThat(landscape.getDomAttribute("src")).isEqualToIgnoringCase("img/landscape.png");
		
	}
	
	@Test
	void explicitlyWait() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/loading-images.html");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		WebElement landscape = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("landscape")));
		assertThat(landscape.getDomAttribute("src")).isEqualToIgnoringCase("img/landscape.png");
	}
	
	
	@Test
	void testSlowCalculator() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/slow-calculator.html");
		
		
		driver.findElement(By.xpath("//span[text() = '1']")).click();
		driver.findElement(By.xpath("//span[text() = '+']")).click();
		driver.findElement(By.xpath("//span[text() = '9']")).click();
		driver.findElement(By.xpath("//span[text() = '=']")).click();
		
		WebDriverWait  wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBe(By.className("screen"), "10"));
	}
	
	@ParameterizedTest
	@ValueSource(strings = "https://bonigarcia.dev/selenium-webdriver-java/loading-images.html")
	void testFluentWait(String path) {
		
		driver.get(path);
		Wait<WebDriver> wait  = new FluentWait<WebDriver>(driver)
				.pollingEvery(Duration.ofMillis(500)) 
				.withTimeout(Duration.ofMillis(5000))
				.ignoring(ElementNotInteractableException.class);
		
		WebElement landscape =  wait.until(ExpectedConditions.presenceOfElementLocated(By.id("landscape")));
		assertThat(landscape.getDomAttribute("src")).isEqualToIgnoringCase("img/landscape.png");
		
	}
	

}
