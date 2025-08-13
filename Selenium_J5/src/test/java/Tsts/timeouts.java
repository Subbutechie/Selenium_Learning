package Tsts;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ScriptTimeoutException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.DriverManagerType;

public class timeouts {
	
	static WebDriver driver;
	
	@BeforeAll
	public static void setup() {
		driver = WebDriverManager.getInstance(DriverManagerType.EDGE).create();		
		driver.manage().window().maximize();
	}
	
	@AfterAll
	public static void teardown() {
		driver.quit();
	}
	
	@Test
	void testPageLoadingTimeOut() {
		driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(1));
		
		assertThatThrownBy(() -> driver.get("https://bonigarcia.dev/selenium-webdriver-java/"))
		.isInstanceOf(TimeoutException.class);
		
	}
	
	@Test
	void testScriptLoadingTimeout() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(3));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		long initMillis = Duration.ofSeconds(5).toMillis();
		String script = "const callback = arguments[arguments.length-1];"
		+"window.setTimeout(callback, "+initMillis+");";
		
		assertThatThrownBy(() -> {js.executeAsyncScript(script);}).isInstanceOf(ScriptTimeoutException.class);
		
		
		
	}

}
