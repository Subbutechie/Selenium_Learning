package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dialogBox {

	static WebDriver driver;

	@BeforeAll
	public static void setUp() {
		driver = WebDriverManager.edgedriver().create();
	}

	@AfterAll
	public static void tearDown() {

		driver.quit();
	}

	@Test
	void testAlert() {

		driver.get("https://bonigarcia.dev/selenium-webdriver-java/dialog-boxes.html");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.findElement(By.id("my-alert")).click();
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	@Test
	void testConfirm() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/dialog-boxes.html");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.findElement(By.id("my-confirm")).click();
		wait.until(ExpectedConditions.alertIsPresent());
		Alert confirm = driver.switchTo().alert();
		assertThat(confirm.getText()).isEqualTo("Is this correct?");
		confirm.dismiss();
	}

	@Test
	void testPrompt() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/dialog-boxes.html");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.findElement(By.id("my-prompt")).click();
		wait.until(ExpectedConditions.alertIsPresent());
		Alert prompt = driver.switchTo().alert();
		assertThat(prompt.getText()).isEqualTo("Please enter your name");
		prompt.sendKeys("SubbaREddy");
		prompt.dismiss();
	}

	@Test
	void testModal() {

		driver.get("https://bonigarcia.dev/selenium-webdriver-java/dialog-boxes.html");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.findElement(By.id("my-modal")).click();
		
		WebElement close = driver.findElement(By.xpath("//button[text() = 'Close']"));
		assertThat(close.getTagName()).isEqualTo("button");
		wait.until(ExpectedConditions.elementToBeClickable(close));
		close.click();

	}

}
