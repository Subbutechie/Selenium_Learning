package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

import io.github.bonigarcia.wdm.WebDriverManager;

public class windowsAndTabs {
	
	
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
	void testNavToTab() {
		
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		String initHandle = driver.getWindowHandle();
		System.out.println(initHandle.toString());
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		assertThat(driver.getWindowHandles().size()).isEqualTo(2);
		
		driver.switchTo().window(initHandle);
		
		driver.close();
		assertThat(driver.getWindowHandles().size()).isEqualTo(1);
	
	}
	
	@Test
	void testNavWindow() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		String initHandle1 = driver.getWindowHandle();
		System.out.println(initHandle1.toString());
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		assertThat(driver.getWindowHandles().size()).isEqualTo(2);
	
		driver.close();
		driver.switchTo().window(initHandle1);	
		assertThat(driver.getWindowHandles().size()).isEqualTo(1);
	
		
	}
	
	

}
