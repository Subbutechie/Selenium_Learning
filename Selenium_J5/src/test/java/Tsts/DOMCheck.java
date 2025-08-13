package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ByIdOrName;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.locators.RelativeLocator.RelativeBy;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.pagefactory.ByChained;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DOMCheck {
	
	static WebDriver driver;
	@BeforeAll
	public static void setup() {
		driver = WebDriverManager.edgedriver().create();
		driver.manage().window().maximize();
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		}
	
	@AfterAll
	public static void tearDown() {
		
		driver.quit();
	}
	
	//Using CssSelector
	@Test
	public void test() {
		
		WebElement checkbox1 = driver.findElement(By.cssSelector("#my-check-1"));
		assertThat(checkbox1.getAttribute("id")).isEqualTo("my-check-1");
		assertThat(checkbox1.isSelected()).isTrue();
		
		WebElement checkbox2 = driver.findElement(By.cssSelector("#my-check-2"));
		assertThat(checkbox2.getAttribute("id")).isEqualTo("my-check-2");
		assertThat(checkbox2.isSelected()).isFalse();
		
		
	}
	
	//Using Xpath
	@Test
	public void test1() {
		WebElement hidden = driver.findElement(By.xpath("//input[@type='hidden']"));
		assertThat(hidden.isDisplayed()).isFalse();
	}
	
	@Test
	void testByXpathAdvanced() {
		WebElement radio1 =  driver.findElement(By.xpath("//*[@type='radio' and @checked]"));
		assertThat(radio1.getDomAttribute("id")).isEqualTo("my-radio-1");
		assertThat(radio1.isSelected()).isTrue();
		
		WebElement radio2 = driver.findElement(By.xpath("//*[@type='radio' and not(@checked)]"));
		assertThat(radio2.getDomAttribute("id")).isEqualTo("my-radio-2");
		assertThat(radio2.isSelected()).isFalse();
	}
	
	//Using the compound locators
	@Test
	public void testCompundLocators() {
		//ByIdOrName
		WebElement fileElement = driver.findElement(new ByIdOrName("my-file"));
		assertThat(fileElement.getDomAttribute("id")).isBlank();
		assertThat(fileElement.getDomAttribute("name")).isNotBlank();
		
		//ByChained
		List<WebElement> rowsInForm = driver.findElements(new ByChained(By.tagName("form"),By.className("row")));
		System.out.println("Number of rows detected are "+rowsInForm.size());
		assertThat(rowsInForm.size()).isEqualTo(1);
		
		//ByAll
		List<WebElement> rowsInForms = driver.findElements(new ByAll(By.tagName("form"),By.className("row")));
		System.out.println("Number of rows detected are "+rowsInForms.size());
		assertThat(rowsInForms.size()).isEqualTo(5);
	}
	
	//Use Relative Locators
	@Test
	public void testRelativeLocators() {
		
		WebElement link = driver.findElement(By.linkText("Return to index"));
		
		RelativeBy relativeby = RelativeLocator.with(By.tagName("input"));
		
		WebElement readOnly = driver.findElement(relativeby.above(link));
		
		assertThat(readOnly.getDomAttribute("name")).isEqualTo("my-readonly");
		
	}
	
	//Uploading file by passing the path of the file Location
	@Test
	public void fileUpload() throws IOException {
		
		
		WebElement inputFile = driver.findElement(By.name("my-file"));
		File tempFile = File.createTempFile("tempfiles", ".temp");
		String filename = tempFile.getAbsolutePath().toString();
		
		inputFile.sendKeys(filename);
		driver.findElement(By.tagName("form")).submit();
	}
	
	//Handling the range sliders using keyboard actions 
	@Test
	public void testSliderRange() {
		WebElement slider =  driver.findElement(By.name("my-range"));
		String initValue = slider.getDomAttribute("value");
		System.out.println("printing initial value :"+initValue);
		//Log.debug("The initial value of the slider is {}",initValue);
		
		for(int i = 0; i<8;i++) {
			slider.sendKeys(Keys.ARROW_RIGHT);
		}
		
		String endValue = slider.getDomAttribute("value");
		System.out.println("printing end value :"+endValue);
		//Log.debug("The end value of the slider is {}",endValue);
		assertThat(endValue).isNotEqualTo(initValue);
		
		
		
		
		
		
		
		
		
		
		
	}
}
