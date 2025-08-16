package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

	public static String captureScreenshot(WebDriver driver, String screenshotName) {

		// create an instance of TakeScreenshot
		TakesScreenshot ts = (TakesScreenshot) driver;

		// capture screenshot as an image file
		File source = ts.getScreenshotAs(OutputType.FILE);

		// define the destination file path
		String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		String destination = System.getProperty("user.dir") + "/screenshots/" + screenshotName + "_" + timestamp
				+ ".png";

		// create destination file object
		File finalDestination = new File(destination);

		try {
			// copy screenshot to destination file
			FileHandler.copy(source, finalDestination);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return destination;
	}

}
