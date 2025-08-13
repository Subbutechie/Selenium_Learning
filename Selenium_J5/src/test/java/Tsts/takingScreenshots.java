/*
 * package Tsts;
 * 
 * import static org.assertj.core.api.Assertions.assertThat;
 * 
 * import java.io.File; import java.io.IOException; import java.nio.file.Files;
 * import java.nio.file.Path; import java.nio.file.Paths; import
 * java.nio.file.StandardCopyOption;
 * 
 * import org.junit.jupiter.api.AfterAll; import
 * org.junit.jupiter.api.BeforeAll; import org.junit.jupiter.api.Test; import
 * org.openqa.selenium.By; import org.openqa.selenium.OutputType; import
 * org.openqa.selenium.TakesScreenshot; import org.openqa.selenium.WebDriver;
 * import org.openqa.selenium.WebElement; import org.slf4j.LoggerFactory;
 * 
 * import io.github.bonigarcia.wdm.WebDriverManager; import
 * io.github.bonigarcia.wdm.config.DriverManagerType;
 * 
 * public class takingScreenshots {
 * 
 * 
 * static WebDriver driver; static final org.slf4j.Logger log =
 * LoggerFactory.getLogger(takingScreenshots.class);
 * 
 * @BeforeAll public static void setup() { driver =
 * WebDriverManager.getInstance(DriverManagerType.EDGE).create();
 * driver.manage().window().maximize(); }
 * 
 * @AfterAll public static void teardown() { driver.quit(); }
 * 
 * 
 * @Test void testScreenShotPNG() throws IOException {
 * driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
 * TakesScreenshot ts = (TakesScreenshot) driver; File screenshot =
 * ts.getScreenshotAs(OutputType.FILE); Path destination =
 * Paths.get("target/screenshot.png");
 * Files.move(screenshot.toPath(),destination,StandardCopyOption.
 * REPLACE_EXISTING); assertThat(destination).exists();
 * 
 * }
 * 
 * @Test void testScreenShotbase64() {
 * driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
 * 
 * TakesScreenshot ts = (TakesScreenshot) driver; String screenshot =
 * ts.getScreenshotAs(OutputType.BASE64);
 * System.out.println(("Screenshot in base64 " +
 * "(you can copy and paste it into a browser navigation bar to watch it)\n" +
 * "data:image/png;base64,"+screenshot+" "));
 * assertThat(screenshot).isNotEmpty(); }
 * 
 * @Test void takewebElementScreenShot() throws IOException {
 * driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
 * 
 * WebElement form = driver.findElement(By.tagName("form")); File
 * partialScreenshot = form.getScreenshotAs(OutputType.FILE); Path destination =
 * Paths.get("webelement-screenshot.png"); File.move(partialScreenshot.toPath(),
 * destination,StandardCopyOption.REPLACE_EXISTING);
 * assertThat(destination).exists();
 * 
 * }
 * 
 * }
 */