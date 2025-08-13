package temp;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class test {
	static WebDriver driver;
	
	@Test
	public static void test() {
		driver = WebDriverManager.edgedriver().create();
		driver.get("https://www.google.com");
	}

}
