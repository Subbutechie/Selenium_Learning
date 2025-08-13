package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dropDown {
	
	static WebDriver driver;
	
	@BeforeAll
	public static void setUp() {
		driver = WebDriverManager.edgedriver().create();
	}
	
	@AfterAll
	public static void tearDown() {
		driver.quit();
	}
	
	//Using Select Helper Class
	@Test
	void testDropdown1() {
		
		driver.navigate().to("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		Select select = new Select(driver.findElement(By.name("my-select")));	
		String optionLabel = "Three";
		select.selectByVisibleText(optionLabel);
		
		assertThat(select.getFirstSelectedOption().getText()).isEqualTo(optionLabel);
	}
	
	//here we handle a dropdown that is created using DataLists
	@Test
	void testDropDown2() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		
		WebElement dataList = driver.findElement(By.name("my-datalist"));
		dataList.click();
		
		WebElement option = driver.findElement(By.xpath("//datalist/option[2]"));
		
		String optionValue = option.getDomAttribute("value");
		dataList.sendKeys(optionValue);
		
		assertThat(optionValue).isEqualTo("New York");		
	}
	
}
