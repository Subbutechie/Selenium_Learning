package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.slf4j.LoggerFactory;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test_1 {
	
	static WebDriver driver;
	static final org.slf4j.Logger log = LoggerFactory.getLogger(Test_1.class);
	@BeforeAll
	public static void setup() {
		driver = WebDriverManager.edgedriver().create();
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void comeon() {
		DesiredCapabilities caps = new
				DesiredCapabilities();
		
		
		//Getting the sessionId that is uniquely created every time the browser is instantiated
		SessionId sessionid = ((RemoteWebDriver) driver).getSessionId();
		assertThat(sessionid).isNotEqualTo(null);
		System.out.println("The session id is"+sessionid);
		log.debug("The SessionId is {}",sessionid.toString());
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		System.out.println(driver.getCurrentUrl());;
		System.out.println(driver.getTitle());
		System.out.println(driver.getPageSource());
	}
	
	@AfterAll
	public static void tearDown() {
		
		driver.quit();
	}
}
