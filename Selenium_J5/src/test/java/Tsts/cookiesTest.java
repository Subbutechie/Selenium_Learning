package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;

import io.github.bonigarcia.wdm.WebDriverManager;

public class cookiesTest {
	
static  WebDriver driver;
	
	@BeforeAll
	public static void setup() {
		driver = WebDriverManager.edgedriver().create();
	}
	
	public static void teardown() {
		driver.quit();
	}
	
	//We use Options interface to manage cookies
	@Test
	void testReadCookies() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/cookies.html");
		
		Options option = driver.manage();
		Set<Cookie> cookies =  option.getCookies();
		assertThat(cookies).hasSize(3);
		
		Cookie username = option.getCookieNamed("username");
		System.out.println(username);
		assertThat(username.getValue()).isEqualTo("John Doe");
		assertThat(username.getPath()).isEqualTo("/");
		
		driver.findElement(By.id("refresh-cookies")).click();
	}
	
	@Test
	void testAddCookies() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/cookies.html");
		
		Options option = driver.manage();
		Cookie newCookie = new Cookie("KeyoftheCookie","valueOftheCookie");
		option.addCookie(newCookie);
		
		String readValue = option.getCookieNamed(newCookie.getName()).getValue(); 
		assertThat(newCookie.getValue()).isEqualTo(readValue);
		
		driver.findElement(By.id("refresh-cookies")).click();
		
	}
	
	@Test
	void testEditCookies() {
		
		driver.get(
				 "https://bonigarcia.dev/selenium-webdriver-java/cookies.html");
				 Options options = driver.manage();
				 Cookie username = options.getCookieNamed("username");
				 Cookie editedCookie = new Cookie(username.getName(), "newvalue");
				 options.addCookie(editedCookie);
				 Cookie readCookie = options.getCookieNamed(username.getName());
				 assertThat(editedCookie).isEqualTo(readCookie);
				 driver.findElement(By.id("refresh-cookies")).click();
	}
	
	
		@Test
		void testDeleteCookies() {
			 driver.get(
			 "https://bonigarcia.dev/selenium-webdriver-java/cookies.html");
			 Options options = driver.manage();
			 Set<Cookie> cookies = options.getCookies();
			 Cookie username = options.getCookieNamed("username");
			 options.deleteCookie(username);
			 assertThat(options.getCookies()).hasSize(cookies.size() - 1);
			 driver.findElement(By.id("refresh-cookies")).click();
		
	}

}
