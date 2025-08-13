package timeouts;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ScriptTimeoutException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class timeOutStrategies {
	

	static WebDriver driver;
	
	@BeforeMethod
	void setup() {
		driver = WebDriverManager.edgedriver().create();
		driver.manage().window().maximize();
	}
	
	@AfterMethod
	void tearDown() {
		driver.quit();
	}
	
	@Test
	void pageLoadOut() {
		driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(1));
		
		
		assertThatThrownBy(() -> driver.get("https://bonigarcia.dev/selenium-webdriver-java/"))
		.isInstanceOf(TimeoutException.class);
		
	}
	
	
	@Test
	 void scriptLoadOut() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		driver.manage().timeouts().scriptTimeout(Duration.ofMillis(3));
		
		assertThatThrownBy(() -> {
			long waitMillis = Duration.ofSeconds(5).toMillis();
			String script = "const callback = arguments[arguments.length-1];"+
			"window.setTimeout(callback, "+waitMillis+");";
			js.executeAsyncScript(script);
			
			
		}).isInstanceOf(ScriptTimeoutException.class);
		
		
		
	}
	
	

}
