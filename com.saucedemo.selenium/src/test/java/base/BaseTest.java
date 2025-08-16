package base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
	public WebDriver driver;
	public Logger logger;
	public Properties prop;

	@BeforeClass
	public void setup() throws IOException {
		FileReader file = new FileReader("./src//test//resources//config.properties");
		prop = new Properties();
		prop.load(file);

		logger = LogManager.getLogger(this.getClass());

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-features=PasswordChange");
		options.addArguments("--start-maximized");
		options.addArguments("--incognito");

		driver = new ChromeDriver(options);

		driver.get(prop.getProperty("URL"));

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	public WebDriver getDriver() {
		return driver;
	}

	@AfterClass
	public void closeBrowser() {
		if (driver != null) {

			try {

				logger.info("logging out from the application");
				WebElement menuButton = driver
						.findElement(By.xpath("//img[@data-test='open-menu']/preceding-sibling::button"));
				menuButton.click();

				WebElement logoutLink = driver.findElement(By.xpath("//a[@data-test='logout-sidebar-link']"));
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(driver -> logoutLink.isDisplayed());
				logoutLink.click();

				logger.info("logout successful");

			} catch (Exception e) {
				logger.warn("Error while logging out: " + e.getMessage());
			}

			try {
				logger.info("waiting for 2 seconds before closing the browser");
				Thread.sleep(2000);
				logger.info("closing the browser");
				driver.quit();
			} catch (InterruptedException e) {
				logger.error("Thread sleep interrupted: " + e.getMessage());
			}

		}
	}

}
