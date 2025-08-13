package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.MalformedURLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowOptions {
	
	static  WebDriver driver;
	
	@BeforeAll
	public static void setup() {
		driver = WebDriverManager.edgedriver().create();
	}
	
	public static void teardown() {
		driver.quit();
	}
	
	@Test
	void testWindow() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		
		Window window =  driver.manage().window();
		
		
		Point initialPosition = window.getPosition();
		Dimension initialdimension = window.getSize();
		System.out.printf("Initial window : position {%s} -- size{%s}",initialPosition,initialdimension);
		window.maximize();
		
		Point maximizedPosition = window.getPosition();
		Dimension maximizedDimension = window.getSize();
		System.out.printf("Final window : position {%s} -- size{%s}",maximizedPosition,maximizedDimension);
		
		assertThat(initialPosition).isNotEqualTo(maximizedPosition);
		assertThat(initialdimension).isNotEqualTo(maximizedDimension);
		
		
	}
	
	
	@Test
	void testHistory() throws MalformedURLException {
		
		String baseUrl = "https://bonigarcia.dev/selenium-webdriver-java/";
		
		String firstPage = baseUrl+ "navigation1.html";
		String secondPage = baseUrl + "navigation2.html";
		String thirdPage = baseUrl+ "navigation3.html";
		
		
		driver.get(firstPage);
		driver.navigate().to(secondPage);
		driver.navigate().to(thirdPage);
		driver.navigate().to("http://www.google.com");
		 //driver.navigate().to(new URL("http://www.google.com"));
		
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		
	}
	
	
}
