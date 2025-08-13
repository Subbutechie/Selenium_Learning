package eventListeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.openqa.selenium.support.events.WebDriverListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.io.Files;

public class MyEventListener implements WebDriverListener{
	
	static final Logger log = LoggerFactory.getLogger(MyEventListener.class);
	
	
	public void afterGet(WebDriver driver, String url) {
		WebDriverListener.super.afterGet(driver, url);
		takeScreenShot(driver);
		
	}
	
	
	public void beforeQuit(WebDriver driver) {
		takeScreenShot(driver);
	}

	private void takeScreenShot(WebDriver driver) {
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File screenshot = ts.getScreenshotAs(OutputType.FILE);
		
		SessionId sessionId = ((RemoteWebDriver) driver).getSessionId();
		Date today = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss.SSS");
		String screenShotFileName = String.format("%s-%s.png", dateFormat.format(today),sessionId);
		
			File destination = new File(screenShotFileName);

		    try {
		        // Use renameTo to move the file
		        boolean success = screenshot.renameTo(destination);
		        if (!success) {
		            log.error("Failed to move screenshot from {} to {}", screenshot, destination);
		        }
		    } catch (Exception e) {
		        log.error("Exception moving screenshot from {} to {}", screenshot, destination, e);
		    }
		}
		
		
	
	
	
	
	

}
