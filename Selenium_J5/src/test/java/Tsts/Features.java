package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.ScriptKey;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.github.bonigarcia.wdm.WebDriverManager;

//Executing the things which are not in-built within the selenium using javaScriptExecutor Interface
public class Features {
	
static WebDriver driver;

static final Logger log = LoggerFactory.getLogger(Features.class); 
	
	@BeforeAll
	public static void setup() {
		EdgeOptions opts = new EdgeOptions();
		opts.setPageLoadStrategy(PageLoadStrategy.NORMAL);
		driver = WebDriverManager.edgedriver().capabilities(opts).create();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
	}
	
	@AfterAll
	public static void tearDown() {
		//driver.quit();
	}
	
	@ParameterizedTest
	@ValueSource(strings = "https://bonigarcia.dev/selenium-webdriver-java/long-page.html")
	void Scrolling(String path) { //There is no built-in function for scrolling a page
		
		driver.get(path);
		JavascriptExecutor js  = (JavascriptExecutor) driver;
		String script = "window.scrollBy(0,1000)";
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
		js.executeScript(script);
		
	}
	
	
	@Test
	void scrollToElement() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/long-page.html");
		JavascriptExecutor js = (JavascriptExecutor)driver; 
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));
		
		WebElement lastElement =  driver.findElement(By.cssSelector("p:last-child"));
		
		String script = "arguments[0].scrollIntoView()";
		js.executeScript(script, lastElement);
		
	}
	
	@Test
	void testInfiniteScroll() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/infinite-scroll.html");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		By pLocator = By.tagName("p");
		List<WebElement> paragraphs =  wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(pLocator, 0));
		
		int initNumberOfPTags = paragraphs.size();
		
		WebElement lastParagraph = driver.findElement(By.xpath("//p["+initNumberOfPTags+"]"));
		
		String script = "arguments[0].scrollIntoView()";
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(script, lastParagraph);
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(pLocator, initNumberOfPTags));
		
	}
	
	@Test
	void testColorPicker() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='color']")));
		
		WebElement colorPicker = driver.findElement(By.xpath("//input[@type='color']")); 
		
		String initColor = colorPicker.getDomAttribute("value");
		log.info("THE INITIAL COLOR IS {}",initColor);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Color red = new Color(255,0,0,1);
		String script = String.format("arguments[0].setAttribute('value','%s');", red.asHex());
		js.executeScript(script, colorPicker);
		
		
		String finalColor = colorPicker.getDomAttribute("value");
		log.info("The final color is {}",finalColor);
		
		assertThat(finalColor).isNotEqualTo(initColor);
		assertThat(Color.fromString(finalColor)).isEqualTo(red);
		}
	
	@Test
	void testPinnedScripts() {
		
		String initPage = "https://bonigarcia.dev/selenium-webdriver-java/";
		driver.get(initPage);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		ScriptKey linkKey =  js.pin("return document.getElementsByTagName('a')[2];");
		
		ScriptKey firstArgKey = js.pin("return arguments[0];");
		
		Set<ScriptKey> pinnedScripts = js.getPinnedScripts();
		assertThat(pinnedScripts).hasSize(2);
		
		WebElement formLink = (WebElement) js.executeScript(linkKey);
		formLink.click();
		
		String message = "Hello World";
		String executeScript = (String) js.executeScript(firstArgKey, message);
		assertThat(executeScript).isEqualTo(message);
		
		js.unpin(linkKey);
		
		assertThat(js.getPinnedScripts()).hasSize(1);
	
	}
	
	@Test
	void testAsyncScript() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		Duration pause = Duration.ofSeconds(2);
		String script = "const callback = arguments[arguments.length-1] ;"
				+ " window.setTimeout(callback," + pause.toMillis()+");" ;
		
		long initMillis = System.currentTimeMillis();
		js.executeAsyncScript(script);
		js.executeScript("window.close()");
		
		Duration elapsed = Duration.ofMillis(System.currentTimeMillis()-initMillis);
		
		System.out.println(elapsed);
		
		assertThat(elapsed).isGreaterThanOrEqualTo(pause);
		
		
	}
	
	
	
	
	
	
	

}
