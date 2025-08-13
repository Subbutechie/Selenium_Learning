package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.html5.LocalStorage;
import org.openqa.selenium.html5.SessionStorage;
import org.openqa.selenium.html5.WebStorage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webStorage {
	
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
	void testWebStorage() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-storage.html");
		WebStorage webStorage = (WebStorage) driver;
		
		LocalStorage localStorage = webStorage.getLocalStorage();
		System.out.printf("Local Storage elements : {%s}",localStorage.size());
		
		SessionStorage sessionStorage = webStorage.getSessionStorage();
		sessionStorage.keySet()
						.forEach(key -> {System.out.printf("Session storage {%s}: {%s}",key,sessionStorage.getItem(key));});
		
		assertThat(sessionStorage.size()).isEqualTo(2);
		 sessionStorage.setItem("new element", "new value");
		 assertThat(sessionStorage.size()).isEqualTo(3);
		 driver.findElement(By.id("display-session")).click();
	}
}
