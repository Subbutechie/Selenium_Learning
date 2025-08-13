package Tsts;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.SystemUtils;
import org.assertj.core.util.Arrays;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;

import io.github.bonigarcia.wdm.WebDriverManager;

public class mouseActions {
	static WebDriver driver;
	
	@BeforeAll
	public static void setUp() {
		
		driver = WebDriverManager.edgedriver().create();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	
	@AfterAll
	public static void tearDown() {
		driver.quit();
	}
	
	@Test
	public void click() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		driver.findElement(By.xpath("//a[text() = 'Navigation']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		//driver.findElement(By.xpath("//a[text() = 'Next']")).click();
		
	}
	
	//Interacting with the checkbox
	@Test
	public void mouseActionsTest() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		WebElement checkbox2 =  driver.findElement(By.id("my-check-2"));
		assertThat(checkbox2.isSelected()).isFalse();
		
		
		
		//Right Click and Double click on dropdowns
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/dropdown-menu.html");
		Actions action = new Actions(driver);
		WebElement dropdown2 = driver.findElement(By.id("my-dropdown-2"));
		action.contextClick(dropdown2).build().perform();
		WebElement contextmenu2 = driver.findElement(By.id("context-menu-2"));
		assertThat(contextmenu2.isDisplayed()).isTrue();
		
		WebElement dropdown3 =   driver.findElement(By.id("my-dropdown-3"));
		action.doubleClick(dropdown3).build().perform();	
		WebElement contextmenu3 = driver.findElement(By.id("context-menu-3"));
		assertThat(contextmenu3.isDisplayed()).isTrue();
		
	}
	@Test
	void mouseOver() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/mouse-over.html");
		Actions actions = new Actions(driver);
		
		List<String> imglist = List.of("compass","calendar","award","landscape");
		
		for(String imagename:imglist) {
			
			String xpath = String.format("//img[@src='img/%s.png']", imagename);
			WebElement image = driver.findElement(By.xpath(xpath));
			actions.moveToElement(image).build().perform(); //Till here the cursor is moved on to the image
			
			WebElement caption = driver.findElement(RelativeLocator.with(By.tagName("div")).near(image));
			
			assertThat(caption.getText()).containsIgnoringCase(imagename);
			
		}
		
	}
	
	@Test
	void dragAndDropTest() {
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/drag-and-drop.html");
		Actions actions = new Actions(driver);
		
		
		
		WebElement draggable = driver.findElement(By.id("draggable"));
		int offset = 100;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Point initPoint = draggable.getLocation();
		actions.dragAndDropBy(draggable, offset, 0)
							.dragAndDropBy(draggable, 0, offset)
							.dragAndDropBy(draggable, -offset, 0)
							.dragAndDropBy(draggable, 0,-offset).build().perform();
		
		
		WebElement target = driver.findElement(By.id("target"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		actions.dragAndDrop(draggable, target).build().perform();
		
	}
	
	@Test
	void testClickAndHold() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/draw-in-canvas.html");
		WebElement canvas = driver.findElement(By.tagName("canvas"));
		Actions actions = new Actions(driver);
		//actions.moveToElement(canvas);
		actions.clickAndHold(canvas);
		
		 int numPoints = 10;
		 int radius = 30;
		 for (int i = 0; i <= numPoints; i++) {
		 double angle = Math.toRadians(360 * i / numPoints);
		 double x = Math.tan(angle) * radius;
		 double y = Math.cos(angle) * radius;
		 actions.moveByOffset((int) x, (int) y);
		 }
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 actions.release(canvas).build().perform();
	}
	
	@Test
	void testCopyAndPaste() {
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
		Actions actions = new Actions(driver);
		WebElement inputText = driver.findElement(By.name("my-text"));
		WebElement textArea = driver.findElement(By.name("my-textarea"));
		
		Keys modifier = SystemUtils.IS_OS_MAC? Keys.COMMAND:Keys.CONTROL;
		actions.sendKeys(inputText, "HI Baby").keyDown(modifier)
						.sendKeys(inputText, "a")
						.sendKeys(inputText, "c")
						.sendKeys(textArea, "v").build().perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		assertThat(inputText.getDomAttribute("value")).isEqualTo(textArea.getDomAttribute("value"));
	}
	
	
}
