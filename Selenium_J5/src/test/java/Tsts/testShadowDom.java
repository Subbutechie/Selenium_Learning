package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testShadowDom {
	
static  WebDriver driver;
	
	@BeforeAll
	public static void setup() {
		driver = WebDriverManager.edgedriver().create();
	}
	
	public static void teardown() {
		driver.quit();
	}
	
	@Test
	void ShadowDomtest() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/shadow-dom.html");
		
		WebElement content = driver.findElement(By.id("content"));
		SearchContext shadowroot = content.getShadowRoot();
		WebElement textElement = shadowroot.findElement(By.cssSelector("p"));
		assertThat(textElement.getText()).isEqualTo("Hello Shadow DOM");
		
	}

}
