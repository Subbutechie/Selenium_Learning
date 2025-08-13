package session;

import static org.assertj.core.api.Assertions.assertThat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetSession {
	
	
	static WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
	}
	
	
	@Test
	static void test1() {
		
		//SessionId is a method under remoteWebDriver Class, so to use that 
		//class we type cast RemoteWebDriver to the WebDriver Instance to use that method
		//For a parent class(WebDriver) to use the methods of the child(RemoteWebDriver) use it needs to be typecasted
		
		SessionId session = ((RemoteWebDriver) driver).getSessionId();
		assertThat(session).isNotNull();
		System.out.println(session);
		
	}
	
	@AfterClass
	void tearDown() {
		driver.quit();
	}
	

}
